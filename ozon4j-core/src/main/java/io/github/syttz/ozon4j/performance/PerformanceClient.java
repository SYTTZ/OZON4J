package io.github.syttz.ozon4j.performance;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.HttpClientKind;
import io.github.syttz.ozon4j.core.ratelimit.RateLimiter;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Ozon Performance（广告/营销）API 客户端。
 *
 * <p>与 {@code OzonClient}（Seller API）的区别：</p>
 * <ul>
 *   <li><b>认证</b>：先用 {@code client_id} / {@code client_secret} 调
 *       {@code POST /api/client/token} 换取 Bearer 令牌，之后所有请求带
 *       {@code Authorization: Bearer <token>}；令牌有效期约 30 分钟，自动刷新</li>
 *   <li><b>地址</b>：{@code https://api-performance.ozon.ru}（LOTMI 为
 *       {@code https://api-performance.lotmi.cn}）</li>
 *   <li><b>参数</b>：多数查询接口的参数在 URL query 上，而非 JSON body</li>
 * </ul>
 *
 * <pre>
 * PerformanceClient client = PerformanceClient.builder()
 *         .clientId("XYZ@advertising.performance.ozon.ru")
 *         .clientSecret("...")
 *         .build();
 *
 * var campaigns = client.campaignApi().listCampaigns(null, null, null, 1L, 20L);
 * </pre>
 *
 * <p>凭据在 Ozon 卖家后台 → 设置 → API 密钥 → Performance 页签创建。</p>
 */
public final class PerformanceClient implements AutoCloseable {

    /** Ozon 全球站 Performance API 地址。 */
    public static final String OZON_BASE_URL = "https://api-performance.ozon.ru";
    /** LOTMI 中国跨境 Performance API 地址。 */
    public static final String LOTMI_BASE_URL = "https://api-performance.lotmi.cn";

    private final String baseUrl;
    private final String clientId;
    private final String clientSecret;
    private final Duration httpTimeout;
    private final Duration tokenRefreshMargin;
    private final RateLimiter rateLimiter;

    /** 缓存中的令牌与到期时间。 */
    private volatile String cachedToken;
    private volatile Instant tokenExpiresAt = Instant.EPOCH;

    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(20))
            .followRedirects(HttpClient.Redirect.NORMAL)
            .build();
    private final ObjectMapper mapper = new ObjectMapper();
    private final Object tokenLock = new Object();

    private volatile io.github.syttz.ozon4j.performance.api.OzonClient api;

    private PerformanceClient(Builder b) {
        this.baseUrl = b.baseUrl;
        this.clientId = b.clientId;
        this.clientSecret = b.clientSecret;
        this.httpTimeout = b.httpTimeout;
        this.tokenRefreshMargin = b.tokenRefreshMargin;
        this.rateLimiter = b.rateLimiter;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** 指向 Performance API 的通用客户端（已自动注入 Bearer 令牌）。 */
    public io.github.syttz.ozon4j.performance.api.OzonClient api() {
        if (api == null) {
            synchronized (this) {
                if (api == null) {
                    api = new io.github.syttz.ozon4j.performance.api.impl.OzonClientImpl(
                            OzonClientConfig.builder()
                                    .baseUrl(baseUrl)
                                    .accessToken("__performance_dynamic__")
                                    .tokenSupplier(this::token)
                                    .httpClientKind(HttpClientKind.JDK_HTTP)
                                    .rateLimit(rateLimiter)
                                    .build());
                }
            }
        }
        return api;
    }

    /** 广告活动相关接口。 */
    public io.github.syttz.ozon4j.performance.api.campaign.CampaignApi campaignApi() {
        return api().campaignApi();
    }

    /** 统计报表相关接口。 */
    public io.github.syttz.ozon4j.performance.api.statistics.StatisticsApi statisticsApi() {
        return api().statisticsApi();
    }

    /** 广告位/创意相关接口。 */
    public io.github.syttz.ozon4j.performance.api.ad.AdApi adApi() {
        return api().adApi();
    }

    /** 商品推广相关接口。 */
    public io.github.syttz.ozon4j.performance.api.product.ProductApi productApi() {
        return api().productApi();
    }

    /** 搜索推广（按订单付费）相关接口。 */
    public io.github.syttz.ozon4j.performance.api.searchpromo.SearchPromoApi searchPromoApi() {
        return api().searchPromoApi();
    }

    /** 供应商相关接口。 */
    public io.github.syttz.ozon4j.performance.api.vendor.VendorApi vendorApi() {
        return api().vendorApi();
    }

    /**
     * 获取当前有效的 Bearer 令牌；过期（或快过期）时自动刷新。
     *
     * <p>允许多线程并发调用：用双检锁保证只会向授权服务发一次请求。</p>
     */
    public String token() {
        String current = cachedToken;
        if (current != null && Instant.now().isBefore(tokenExpiresAt)) {
            return current;
        }
        synchronized (tokenLock) {
            if (cachedToken != null && Instant.now().isBefore(tokenExpiresAt)) {
                return cachedToken;
            }
            try {
                fetchToken();
            } catch (IOException e) {
                throw new IllegalStateException("获取 Performance 令牌失败：" + e.getMessage(), e);
            }
            return cachedToken;
        }
    }

    private void fetchToken() throws IOException {
        String requestBody = mapper.writeValueAsString(Map.of(
                "client_id", clientId,
                "client_secret", clientSecret,
                "grant_type", "client_credentials"));

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/api/client/token"))
                .timeout(httpTimeout)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody, StandardCharsets.UTF_8))
                .build();

        HttpResponse<String> response;
        try {
            response = httpClient.send(request, HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException("获取令牌被中断", e);
        }

        int status = response.statusCode();
        String body = response.body() == null ? "" : response.body();
        if (status < 200 || status >= 300) {
            throw new IOException("获取 Performance 令牌失败：HTTP " + status + " " + brief(body));
        }

        JsonNode root = mapper.readTree(body);
        String token = root.path("access_token").asText("");
        if (token.isBlank()) {
            throw new IOException("响应缺少 access_token：" + brief(body));
        }
        long expiresIn = root.path("expires_in").asLong(1800);
        this.cachedToken = token;
        // 提前刷新（默认提前 60 秒），避免临界点过期
        this.tokenExpiresAt = Instant.now().plusSeconds(expiresIn)
                .minus(tokenRefreshMargin);
    }

    private static String brief(String s) {
        String one = s.replaceAll("\\s+", " ").strip();
        return one.length() > 200 ? one.substring(0, 200) + "..." : one;
    }

    @Override
    public void close() {
        // 释放 http 客户端（JDK 的无需显式关闭）
    }

    public static final class Builder {
        private String baseUrl = OZON_BASE_URL;
        private String clientId;
        private String clientSecret;
        private Duration httpTimeout = Duration.ofSeconds(30);
        private Duration tokenRefreshMargin = Duration.ofSeconds(60);
        private RateLimiter rateLimiter;

        /** 指向 Ozon 全球站 Performance API（默认）。 */
        public Builder baseUrl(String baseUrl) {
            this.baseUrl = trimSlash(baseUrl);
            return this;
        }

        /** 使用 LOTMI（中国跨境）Performance API。 */
        public Builder lotmi() {
            this.baseUrl = LOTMI_BASE_URL;
            return this;
        }

        /** Ozon 卖家后台 → 设置 → API 密钥 → Performance 页签中的 client_id。 */
        public Builder clientId(String clientId) {
            this.clientId = clientId;
            return this;
        }

        /** 同上页面的 client_secret。 */
        public Builder clientSecret(String clientSecret) {
            this.clientSecret = clientSecret;
            return this;
        }

        /** 单个 HTTP 请求超时（默认 30s）。 */
        public Builder httpTimeout(Duration timeout) {
            this.httpTimeout = timeout;
            return this;
        }

        /** 令牌过期前提前刷新的时间（默认 60s）。 */
        public Builder tokenRefreshMargin(Duration margin) {
            this.tokenRefreshMargin = margin;
            return this;
        }

        /** 限流器（可选）。 */
        public Builder rateLimit(RateLimiter rateLimiter) {
            this.rateLimiter = rateLimiter;
            return this;
        }

        public PerformanceClient build() {
            if (clientId == null || clientId.isBlank()) {
                throw new IllegalStateException("clientId 不能为空（Ozon 卖家后台 → 设置 → API 密钥 → Performance）");
            }
            if (clientSecret == null || clientSecret.isBlank()) {
                throw new IllegalStateException("clientSecret 不能为空");
            }
            return new PerformanceClient(this);
        }

        private static String trimSlash(String s) {
            if (s == null || s.isBlank()) return OZON_BASE_URL;
            String r = s.strip();
            while (r.endsWith("/")) r = r.substring(0, r.length() - 1);
            return r;
        }
    }
}
