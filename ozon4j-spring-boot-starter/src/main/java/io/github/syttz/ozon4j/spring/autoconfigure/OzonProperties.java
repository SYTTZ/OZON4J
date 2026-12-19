package io.github.syttz.ozon4j.spring.autoconfigure;

import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import io.github.syttz.ozon4j.core.config.OzonEnvironment;
import io.github.syttz.ozon4j.core.http.HttpClientKind;
import io.github.syttz.ozon4j.core.ratelimit.RateLimitAlgorithm;
import io.github.syttz.ozon4j.core.ratelimit.RateLimitParams;
import io.github.syttz.ozon4j.core.ratelimit.RateLimiter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

/**
 * Ozon 客户端配置，前缀 {@code ozon}。
 *
 * <p>配置统一分为两个<b>平级</b>的子部分，各自独立配置：</p>
 * <ul>
 *   <li>{@code ozon.seller.*} —— Seller API（{@code api-seller.*}）</li>
 *   <li>{@code ozon.performance.*} —— Performance API（{@code api-performance.*}）</li>
 * </ul>
 *
 * <pre>
 * ozon:
 *   # 公共设置（可选）
 *   call-timeout: 60s
 *   max-retries: 3
 *   retry-base-millis: 500
 *   http-client: JDK_HTTP
 *
 *   seller:
 *     client-id: "123456"
 *     api-key: "xxxxxxxx-xxxx"
 *     environment: LOTMI
 *
 *   performance:
 *     client-id: "XYZ@advertising.performance.ozon.ru"
 *     client-secret: "..."
 *     environment: LOTMI
 * </pre>
 *
 * <p>两个子部分都可以单独配置，也可以同时配置（同一个 {@code OzonClient} 上
 * 通过 {@code client.seller()} / {@code client.performance()} 访问）。</p>
 */
@ConfigurationProperties(prefix = "ozon")
public class OzonProperties {

    // ------------------------------------------------------------ 公共设置（两个子部分共享）

    /** 单个调用超时，默认 60 秒。 */
    private Duration callTimeout = Duration.ofSeconds(60);

    /** 失败重试次数，只对 429/5xx/网络错误生效，默认 0（不重试）。 */
    private int maxRetries = 0;

    /** 指数退避基准毫秒数，第 n 次重试等待 retryBaseMillis * 2^n。 */
    private long retryBaseMillis = 500;

    /**
     * HTTP 实现：默认 JDK_HTTP（零第三方依赖）；OK_HTTP 需要额外引入 okhttp。
     * name 显式指定为 http-client：Boot 对连续多个大写开头的字段名猜不出 kebab 形式。
     */
    private HttpClientKind httpClientKind = HttpClientKind.JDK_HTTP;

    /** 是否启用 OzonClient 自动配置（默认 true）。 */
    private boolean enabled = true;

    /** Seller API 子部分配置。 */
    private OzonSellerProperties seller = new OzonSellerProperties();

    /** Performance API 子部分配置。 */
    private OzonPerformanceProperties performance = new OzonPerformanceProperties();

    // ------------------------------------------------------------ getters / setters

    public Duration getCallTimeout() {
        return callTimeout;
    }

    public void setCallTimeout(Duration callTimeout) {
        this.callTimeout = callTimeout;
    }

    public int getMaxRetries() {
        return maxRetries;
    }

    public void setMaxRetries(int maxRetries) {
        this.maxRetries = maxRetries;
    }

    public long getRetryBaseMillis() {
        return retryBaseMillis;
    }

    public void setRetryBaseMillis(long retryBaseMillis) {
        this.retryBaseMillis = retryBaseMillis;
    }

    public HttpClientKind getHttpClientKind() {
        return httpClientKind;
    }

    public void setHttpClientKind(HttpClientKind httpClientKind) {
        this.httpClientKind = httpClientKind;
    }

    /** 别名 setter：让 {@code ozon.http-client} 与 {@code ozon.http-client-kind} 都能绑定。 */
    public void setHttpClient(HttpClientKind httpClientKind) {
        this.httpClientKind = httpClientKind;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public OzonSellerProperties getSeller() {
        return seller;
    }

    public void setSeller(OzonSellerProperties seller) {
        this.seller = seller;
    }

    public OzonPerformanceProperties getPerformance() {
        return performance;
    }

    public void setPerformance(OzonPerformanceProperties performance) {
        this.performance = performance;
    }

    /**
     * 是否配置了 Seller 凭据（client-id 与 api-key 都非空）。
     */
    public boolean hasSellerCredentials() {
        return seller != null
                && seller.getClientId() != null && !seller.getClientId().isBlank()
                && seller.getApiKey() != null && !seller.getApiKey().isBlank();
    }

    /**
     * 转成 core 的配置；公共项 + Seller 凭据 + Performance 凭据。
     */
    public OzonClientConfig toClientConfig() {
        var b = OzonClientConfig.builder()
                .callTimeout(callTimeout)
                .maxRetries(maxRetries)
                .retryBaseMillis(retryBaseMillis)
                .httpClientKind(httpClientKind == null ? HttpClientKind.JDK_HTTP : httpClientKind);
        if (rateLimitPerSecond > 0) {
            var params = RateLimitParams.builder().burst(Math.max(1, rateLimitBurst)).build();
            b.rateLimit(RateLimiter.create(rateLimitAlgorithm, rateLimitPerSecond, params));
        }
        // Seller 子部分
        if (seller != null) {
            b.clientId(seller.getClientId())
                    .apiKey(seller.getApiKey())
                    .baseUrl(seller.resolveBaseUrl());
            if (seller.getCallTimeout() != null) {
                b.callTimeout(seller.getCallTimeout());
            }
            if (seller.getMaxRetries() != null) {
                b.maxRetries(seller.getMaxRetries());
            }
            if (seller.getRetryBaseMillis() != null) {
                b.retryBaseMillis(seller.getRetryBaseMillis());
            }
        }
        // Performance 子部分
        if (performance != null && performance.isEnabled()
                && performance.getClientId() != null && !performance.getClientId().isBlank()
                && performance.getClientSecret() != null && !performance.getClientSecret().isBlank()) {
            b.performanceClientId(performance.getClientId())
                    .performanceClientSecret(performance.getClientSecret())
                    .performanceBaseUrl(performance.resolveBaseUrl())
                    .performanceHttpTimeout(performance.getHttpTimeout())
                    .performanceTokenRefreshMargin(performance.getTokenRefreshMargin());
        }
        return b.build();
    }

    // ------------------------------------------------------------ 限流（公共）

    private int rateLimitPerSecond = 0;
    private RateLimitAlgorithm rateLimitAlgorithm = RateLimitAlgorithm.TOKEN_BUCKET;
    private int rateLimitBurst = 1;

    public int getRateLimitPerSecond() {
        return rateLimitPerSecond;
    }

    public void setRateLimitPerSecond(int rateLimitPerSecond) {
        this.rateLimitPerSecond = rateLimitPerSecond;
    }

    public RateLimitAlgorithm getRateLimitAlgorithm() {
        return rateLimitAlgorithm;
    }

    public void setRateLimitAlgorithm(RateLimitAlgorithm rateLimitAlgorithm) {
        this.rateLimitAlgorithm = rateLimitAlgorithm;
    }

    public int getRateLimitBurst() {
        return rateLimitBurst;
    }

    public void setRateLimitBurst(int rateLimitBurst) {
        this.rateLimitBurst = rateLimitBurst;
    }
}
