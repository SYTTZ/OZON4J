package io.github.syttz.ozon4j.performance;

import io.github.syttz.ozon4j.core.api.OzonClient;
import io.github.syttz.ozon4j.core.api.impl.OzonClientImpl;
import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import io.github.syttz.ozon4j.core.http.PerformanceTokenProvider;
import io.github.syttz.ozon4j.core.ratelimit.RateLimiter;

import java.time.Duration;

/**
 * Ozon Performance（广告/营销）API 客户端 —— <b>已废弃，保留兼容</b>。
 *
 * <p>0.2.3 引入的独立客户端。从 0.2.4 起，Performance 已合并为
 * {@link io.github.syttz.ozon4j.core.api.OzonClient} 门面下的子类型：</p>
 *
 * <pre>
 * OzonClient client = new OzonClientImpl(OzonClientConfig.builder()
 *         .clientId("seller-client-id").apiKey("seller-api-key")
 *         .performanceClientId("XYZ@advertising.performance.ozon.ru")
 *         .performanceClientSecret("...")
 *         .build());
 *
 * client.performance().campaignApi().listCampaigns(null, null, null, 1L, 20L);
 * </pre>
 *
 * <p>本类只是兼容旧代码的薄包装，新代码请直接用 {@code client.performance()}。</p>
 *
 * @deprecated 用 {@link io.github.syttz.ozon4j.core.api.OzonClient#performance()} 替代。
 */
@Deprecated
public final class PerformanceClient implements AutoCloseable {

    /** Ozon 全球站 Performance API 地址。 */
    public static final String OZON_BASE_URL = PerformanceTokenProvider.OZON_BASE_URL;
    /** LOTMI 中国跨境 Performance API 地址。 */
    public static final String LOTMI_BASE_URL = PerformanceTokenProvider.LOTMI_BASE_URL;

    private final OzonClient delegate;
    private final PerformanceTokenProvider tokenProvider;

    private PerformanceClient(Builder b) {
        this.tokenProvider = new PerformanceTokenProvider(b.baseUrl, b.clientId, b.clientSecret,
                b.httpTimeout, b.tokenRefreshMargin);
        var cfgBuilder = OzonClientConfig.builder()
                .performanceClientId(b.clientId)
                .performanceClientSecret(b.clientSecret)
                .performanceBaseUrl(b.baseUrl)
                .performanceTokenCallTimeout(b.httpTimeout)
                .performanceTokenRefreshMargin(b.tokenRefreshMargin)
                // Seller 凭据占位：只使用 Performance 子客户端，Seller 侧不会被调用
                .accessToken("__performance_only__");
        if (b.rateLimiter != null) {
            cfgBuilder.rateLimit(b.rateLimiter);
        }
        this.delegate = new OzonClientImpl(cfgBuilder.build());
    }

    public static Builder builder() {
        return new Builder();
    }

    /**
     * 旧的通用客户端入口（已废弃）：现在直接暴露统一的 Performance 子类型。
     *
     * @deprecated 直接用 {@code client.performance()}。
     */
    @Deprecated
    public io.github.syttz.ozon4j.core.api.PerformanceClient api() {
        return delegate.performance();
    }

    @Deprecated
    public io.github.syttz.ozon4j.core.api.performance.campaign.CampaignApi campaignApi() {
        return delegate.performance().campaignApi();
    }

    @Deprecated
    public io.github.syttz.ozon4j.core.api.performance.statistics.StatisticsApi statisticsApi() {
        return delegate.performance().statisticsApi();
    }

    @Deprecated
    public io.github.syttz.ozon4j.core.api.performance.ad.AdApi adApi() {
        return delegate.performance().adApi();
    }

    @Deprecated
    public io.github.syttz.ozon4j.core.api.performance.product.ProductApi productApi() {
        return delegate.performance().productApi();
    }

    @Deprecated
    public io.github.syttz.ozon4j.core.api.performance.searchpromo.SearchPromoApi searchPromoApi() {
        return delegate.performance().searchPromoApi();
    }

    @Deprecated
    public io.github.syttz.ozon4j.core.api.performance.vendor.VendorApi vendorApi() {
        return delegate.performance().vendorApi();
    }

    /** 获取当前有效的 Bearer 令牌（兼容保留；新代码不需要手动令牌）。 */
    @Deprecated
    public String token() {
        return tokenProvider.token();
    }

    @Override
    public void close() {
        delegate.close();
    }

    public static final class Builder {
        private String baseUrl = OZON_BASE_URL;
        private String clientId;
        private String clientSecret;
        private Duration httpTimeout = Duration.ofSeconds(30);
        private Duration tokenRefreshMargin = Duration.ofSeconds(60);
        private RateLimiter rateLimiter;

        public Builder baseUrl(String baseUrl) {
            this.baseUrl = baseUrl == null || baseUrl.isBlank() ? OZON_BASE_URL : stripSlash(baseUrl);
            return this;
        }

        public Builder lotmi() {
            this.baseUrl = LOTMI_BASE_URL;
            return this;
        }

        public Builder clientId(String clientId) {
            this.clientId = clientId;
            return this;
        }

        public Builder clientSecret(String clientSecret) {
            this.clientSecret = clientSecret;
            return this;
        }

        public Builder httpTimeout(Duration timeout) {
            this.httpTimeout = timeout;
            return this;
        }

        public Builder tokenRefreshMargin(Duration margin) {
            this.tokenRefreshMargin = margin;
            return this;
        }

        public Builder rateLimit(RateLimiter rateLimiter) {
            this.rateLimiter = rateLimiter;
            return this;
        }

        public PerformanceClient build() {
            if (clientId == null || clientId.isBlank()) {
                throw new IllegalStateException("clientId 不能为空");
            }
            if (clientSecret == null || clientSecret.isBlank()) {
                throw new IllegalStateException("clientSecret 不能为空");
            }
            return new PerformanceClient(this);
        }

        private static String stripSlash(String s) {
            String r = s.strip();
            while (r.endsWith("/")) r = r.substring(0, r.length() - 1);
            return r;
        }
    }
}
