package io.github.syttz.ozon4j.spring.autoconfigure;

import io.github.syttz.ozon4j.core.ratelimit.RateLimit;
import io.github.syttz.ozon4j.core.ratelimit.RateLimitAlgorithm;
import io.github.syttz.ozon4j.core.ratelimit.RateLimitParams;
import io.github.syttz.ozon4j.core.ratelimit.RateLimiter;
import io.github.syttz.ozon4j.performance.PerformanceClient;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

/**
 * Ozon Performance API（营销/广告）配置，前缀 {@code ozon.performance}。
 *
 * <p>与 Seller API 的配置（{@code ozon.*}）<b>完全独立</b>：</p>
 * <ul>
 *   <li>凭据是 Performance 自己的 {@code client_id} / {@code client_secret}
 *       （卖家后台 → 设置 → API 密钥 → Performance 页签），
 *       <b>不是</b> Seller 的 {@code Client-Id} / {@code Api-Key}</li>
 *   <li>地址是 {@code api-performance.ozon.ru}，不是 {@code api-seller.ozon.ru}</li>
 * </ul>
 *
 * <pre>
 * ozon:
 *   performance:
 *     client-id: "XYZ@advertising.performance.ozon.ru"
 *     client-secret: "..."
 *     environment: LOTMI          # 可选：OZON（默认）/ LOTMI
 *     rate-limit-per-second: 10
 * </pre>
 */
@ConfigurationProperties(prefix = "ozon.performance")
public class OzonPerformanceProperties {

    /**
     * Performance API 的 client_id。
     * 在 Ozon 卖家后台 → 设置 → API 密钥 → <b>Performance</b> 页签创建。
     */
    private String clientId;

    /** 同上页面的 client_secret。 */
    private String clientSecret;

    /**
     * 环境：{@code OZON}（默认，api-performance.ozon.ru）或 {@code LOTMI}
     * （api-performance.lotmi.cn）。{@code SANDBOX} 无对应 Performance 地址，会报错。
     */
    private io.github.syttz.ozon4j.core.config.OzonEnvironment environment;

    /** 直接指定地址；设置后优先于 environment。 */
    private String baseUrl;

    /** 单个请求超时，默认 30 秒。 */
    private Duration httpTimeout = Duration.ofSeconds(30);

    /** 令牌过期前提前刷新的时间，默认 60 秒。 */
    private Duration tokenRefreshMargin = Duration.ofSeconds(60);

    /** 限流速率（每秒），默认 0 = 不限流。 */
    private int rateLimitPerSecond = 0;

    /** 限流算法，默认 TOKEN_BUCKET。 */
    private RateLimitAlgorithm rateLimitAlgorithm = RateLimitAlgorithm.TOKEN_BUCKET;

    /** 令牌桶容量，默认 1。 */
    private int rateLimitBurst = 1;

    /** 是否启用自动配置，默认 true。 */
    private boolean enabled = true;

    /** 生效的 API 地址；未显式配置时为 null，由 environment 决定。 */
    public String resolveBaseUrl() {
        if (baseUrl != null && !baseUrl.isBlank()) {
            return baseUrl;
        }
        if (environment == null) {
            return PerformanceClient.OZON_BASE_URL;
        }
        return switch (environment) {
            case OZON -> PerformanceClient.OZON_BASE_URL;
            case LOTMI -> PerformanceClient.LOTMI_BASE_URL;
            case SANDBOX -> throw new IllegalStateException(
                    "Performance API 没有 SANDBOX 环境，请用 OZON 或 LOTMI");
        };
    }

    /** 按当前配置构建 PerformanceClient（凭据缺失时抛出清晰错误）。 */
    public PerformanceClient toPerformanceClient() {
        if (isBlank(clientId) || isBlank(clientSecret)) {
            throw new IllegalStateException(
                    "缺少 Performance API 凭据：请在配置中设置 ozon.performance.client-id 与 "
                            + "ozon.performance.client-secret（在 Ozon 卖家后台 → 设置 → API 密钥 → "
                            + "Performance 页签创建，注意与 Seller 的 Client-Id / Api-Key 不是同一套）；"
                            + "或设置 ozon.performance.enabled=false 关闭");
        }
        var builder = PerformanceClient.builder()
                .baseUrl(resolveBaseUrl())
                .clientId(clientId)
                .clientSecret(clientSecret)
                .httpTimeout(httpTimeout)
                .tokenRefreshMargin(tokenRefreshMargin);
        if (rateLimitPerSecond > 0) {
            var params = RateLimitParams.builder().burst(Math.max(1, rateLimitBurst)).build();
            builder.rateLimit(RateLimiter.create(rateLimitAlgorithm, rateLimitPerSecond, params));
        }
        return builder.build();
    }

    private static boolean isBlank(String s) {
        return s == null || s.isBlank();
    }

    // ---------------------------------------------------------------- getters / setters

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getClientSecret() {
        return clientSecret;
    }

    public void setClientSecret(String clientSecret) {
        this.clientSecret = clientSecret;
    }

    public io.github.syttz.ozon4j.core.config.OzonEnvironment getEnvironment() {
        return environment;
    }

    public void setEnvironment(io.github.syttz.ozon4j.core.config.OzonEnvironment environment) {
        this.environment = environment;
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public Duration getHttpTimeout() {
        return httpTimeout;
    }

    public void setHttpTimeout(Duration httpTimeout) {
        this.httpTimeout = httpTimeout;
    }

    public Duration getTokenRefreshMargin() {
        return tokenRefreshMargin;
    }

    public void setTokenRefreshMargin(Duration tokenRefreshMargin) {
        this.tokenRefreshMargin = tokenRefreshMargin;
    }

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

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
