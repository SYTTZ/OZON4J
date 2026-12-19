package io.github.syttz.ozon4j.core.config;

import io.github.syttz.ozon4j.core.http.HttpClientKind;
import okhttp3.OkHttpClient;

import java.time.Duration;

/**
 * Ozon client 配置。用 builder 构造，所有项都有合理默认值。
 *
 * <pre>
 * OzonClientConfig config = OzonClientConfig.builder()
 *         .clientId("123")
 *         .apiKey("xxx")
 *         .build();
 * </pre>
 */
public final class OzonClientConfig {

    /** 默认网关（文档里的 servers.url 是协议相对的 //api-seller.ozon.ru）。 */
    public static final String DEFAULT_BASE_URL = "https://api-seller.ozon.ru";

    final String baseUrl;
    final String clientId;
    final String apiKey;
    /**
     * OAuth2 Bearer 令牌（沙箱或私密应用走 OAuth 流程时使用）。
     * 非空时改用 {@code Authorization: Bearer <token>} 鉴权，不再发 Client-Id / Api-Key。
     */
    final String accessToken;
    final Duration callTimeout;
    /** 重试相关字段用 volatile 保存，允许运行时通过 setter 调整。 */
    private volatile int maxRetries;
    private volatile long retryBaseMillis;
    final HttpClientKind httpClientKind;
    final OkHttpClient okHttpClient;
    /** 限流器；null 表示不限流。 */
    final io.github.syttz.ozon4j.core.ratelimit.RateLimiter rateLimiter;

    /**
     * 动态令牌供应者（如 Performance API 的 OAuth2 令牌会自动过期）。
     * 非 null 时每次请求都向它取当前有效令牌，优先于 {@link #accessToken}。
     */
    final java.util.function.Supplier<String> tokenSupplier;

    // ------------------------------------------------ Performance API（营销/广告）
    /** Performance API 的 client_id（不是 Seller 的 clientId）。 */
    final String performanceClientId;
    /** Performance API 的 client_secret（不是 Seller 的 apiKey）。 */
    final String performanceClientSecret;
    /** Performance API 地址；null 时按 performanceEnvironment 决定。 */
    final String performanceBaseUrl;
    /** Performance 环境（OZON / LOTMI），默认 OZON。 */
    final OzonEnvironment performanceEnvironment;
    /** Performance 申请令牌请求的超时，默认 30 秒。 */
    final Duration performanceTokenCallTimeout;
    /** Performance 令牌过期前提前刷新的时间，默认 60 秒。 */
    final Duration performanceTokenRefreshMargin;

    private OzonClientConfig(Builder b) {
        this.baseUrl = trimTrailingSlash(b.baseUrl);
        this.clientId = b.clientId;
        this.apiKey = b.apiKey;
        this.accessToken = b.accessToken;
        this.callTimeout = b.callTimeout;
        this.maxRetries = b.maxRetries;
        this.retryBaseMillis = b.retryBaseMillis;
        this.httpClientKind = b.httpClientKind;
        this.rateLimiter = b.rateLimiter;
        this.tokenSupplier = b.tokenSupplier;
        this.okHttpClient = b.okHttpClient;
        this.performanceClientId = b.performanceClientId;
        this.performanceClientSecret = b.performanceClientSecret;
        this.performanceBaseUrl = b.performanceBaseUrl;
        this.performanceEnvironment = b.performanceEnvironment;
        this.performanceTokenCallTimeout = b.performanceTokenCallTimeout;
        this.performanceTokenRefreshMargin = b.performanceTokenRefreshMargin;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public String getClientId() {
        return clientId;
    }

    public String getApiKey() {
        return apiKey;
    }

    public Duration getCallTimeout() {
        return callTimeout;
    }

    /** 失败重试次数（只对 429/5xx/网络错误生效），0 表示不重试。 */
    public int getMaxRetries() {
        return maxRetries;
    }

    /** 运行时修改重试次数。 */
    public void setMaxRetries(int maxRetries) {
        this.maxRetries = Math.max(0, maxRetries);
    }

    /** 指数退避的基准毫秒数：第 n 次重试等待 retryBaseMillis * 2^n。 */
    public long getRetryBaseMillis() {
        return retryBaseMillis;
    }

    /** 运行时修改退避基准。 */
    public void setRetryBaseMillis(long retryBaseMillis) {
        this.retryBaseMillis = Math.max(0, retryBaseMillis);
    }

    /**
     * 使用的 HTTP 实现，默认 {@link HttpClientKind#JDK_HTTP}（零第三方依赖）。
     * 选 {@link HttpClientKind#OK_HTTP} 时需要额外引入 okhttp。
     */
    public HttpClientKind getHttpClientKind() {
        return httpClientKind;
    }

    /**
     * 外部传入的 OkHttpClient（仅 {@link HttpClientKind#OK_HTTP} 时生效），
     * 用于复用企业已有的代理 / 拦截器 / 连接池；为 null 时由 client 自建。
     */
    public OkHttpClient getOkHttpClient() {
        return okHttpClient;
    }

    /** 当前 baseUrl 对应的预置环境；自定义地址时返回 {@link OzonEnvironment#OZON}。 */
    public OzonEnvironment getEnvironment() {
        return OzonEnvironment.fromUrl(baseUrl);
    }

    /** 限流器；null 表示不限流（直接发送）。 */
    public io.github.syttz.ozon4j.core.ratelimit.RateLimiter getRateLimiter() {
        return rateLimiter;
    }

    /** OAuth2 Bearer 令牌；为 null 时使用 Client-Id + Api-Key 鉴权。 */
    public String getAccessToken() {
        return accessToken;
    }

    /** 动态令牌供应者；为 null 时用静态 {@link #accessToken}。 */
    public java.util.function.Supplier<String> getTokenSupplier() {
        return tokenSupplier;
    }

    // ---------------------------------------------------------------- Performance 配置

    /** Performance API 的 client_id；未配置则无法使用 Performance 子客户端。 */
    public String getPerformanceClientId() {
        return performanceClientId;
    }

    /** Performance API 的 client_secret。 */
    public String getPerformanceClientSecret() {
        return performanceClientSecret;
    }

    /** 是否配置了 Performance 凭据。 */
    public boolean hasPerformance() {
        return performanceClientId != null && !performanceClientId.isBlank()
                && performanceClientSecret != null && !performanceClientSecret.isBlank();
    }

    /**
     * 解析 Performance API 地址：优先显式 baseUrl，其次 environment，默认 Ozon 全球站。
     */
    public String resolvePerformanceBaseUrl() {
        if (performanceBaseUrl != null && !performanceBaseUrl.isBlank()) {
            return trimTrailingSlash(performanceBaseUrl);
        }
        if (performanceEnvironment == OzonEnvironment.LOTMI) {
            return io.github.syttz.ozon4j.core.http.PerformanceTokenProvider.LOTMI_BASE_URL;
        }
        return io.github.syttz.ozon4j.core.http.PerformanceTokenProvider.OZON_BASE_URL;
    }

    /** Performance 申请令牌请求的超时（默认 30 秒）。 */
    public Duration getPerformanceHttpTimeout() {
        return performanceTokenCallTimeout;
    }

    /** Performance 令牌过期前提前刷新的时间（默认 60 秒）。 */
    public Duration getPerformanceTokenRefreshMargin() {
        return performanceTokenRefreshMargin;
    }

    private static String trimTrailingSlash(String s) {
        if (s == null || s.isBlank()) {
            return DEFAULT_BASE_URL;
        }
        String r = s.trim();
        while (r.endsWith("/")) {
            r = r.substring(0, r.length() - 1);
        }
        return r;
    }

    public static final class Builder {
        private String baseUrl = DEFAULT_BASE_URL;
        private String clientId;
        private String apiKey;
        private String accessToken;
        private Duration callTimeout = Duration.ofSeconds(60);
        private int maxRetries = 0;
        private long retryBaseMillis = 500;
        private HttpClientKind httpClientKind = HttpClientKind.JDK_HTTP;
        private io.github.syttz.ozon4j.core.ratelimit.RateLimiter rateLimiter;
        private java.util.function.Supplier<String> tokenSupplier;
        private OkHttpClient okHttpClient;
        private String performanceClientId;
        private String performanceClientSecret;
        private String performanceBaseUrl;
        private OzonEnvironment performanceEnvironment;
        private Duration performanceTokenCallTimeout = Duration.ofSeconds(30);
        private Duration performanceTokenRefreshMargin = Duration.ofSeconds(60);

        public Builder baseUrl(String baseUrl) {
            this.baseUrl = baseUrl;
            return this;
        }

        public Builder clientId(String clientId) {
            this.clientId = clientId;
            return this;
        }

        public Builder apiKey(String apiKey) {
            this.apiKey = apiKey;
            return this;
        }

        public Builder callTimeout(Duration callTimeout) {
            this.callTimeout = callTimeout;
            return this;
        }

        /** 默认 0（不重试）；429/5xx/网络错误可重试。 */
        public Builder maxRetries(int maxRetries) {
            this.maxRetries = Math.max(0, maxRetries);
            return this;
        }

        public Builder retryBaseMillis(long retryBaseMillis) {
            this.retryBaseMillis = Math.max(0, retryBaseMillis);
            return this;
        }

        /** 选择 HTTP 实现；默认 {@link HttpClientKind#JDK_HTTP}。 */
        public Builder httpClientKind(HttpClientKind httpClientKind) {
            this.httpClientKind = httpClientKind == null ? HttpClientKind.JDK_HTTP : httpClientKind;
            return this;
        }

        /** 外部 OkHttpClient（自动把实现切到 {@link HttpClientKind#OK_HTTP}）。 */
        public Builder okHttpClient(OkHttpClient okHttpClient) {
            this.okHttpClient = okHttpClient;
            if (okHttpClient != null) {
                this.httpClientKind = HttpClientKind.OK_HTTP;
            }
            return this;
        }

        /**
         * 指定环境（生产 / LOTMI 中国跨境 / 沙箱），等价于设置对应的 baseUrl。
         *
         * <pre>
         * OzonClientConfig.builder()
         *         .environment(OzonEnvironment.LOTMI)
         *         .clientId("...").apiKey("...")
         *         .build();
         * </pre>
         *
         * <p>若同时调用 {@link #baseUrl(String)}，以最后调用的为准。</p>
         */
        public Builder environment(OzonEnvironment environment) {
            if (environment != null) {
                this.baseUrl = environment.url();
            }
            return this;
        }

        /**
         * 设置限流器。
         *
         * <pre>
         * // 令牌桶 20 req/s（实测 LOTMI 安全上限）
         * .rateLimit(RateLimit.tokens(20))
         * </pre>
         *
         * <p>不设置则不限流（每次请求立即发送）。</p>
         */
        public Builder rateLimit(io.github.syttz.ozon4j.core.ratelimit.RateLimiter rateLimiter) {
            this.rateLimiter = rateLimiter;
            return this;
        }

        /** 使用 OAuth2 Bearer 令牌鉴权（沙箱/私密应用）。设置后无需 clientId/apiKey。 */
        public Builder accessToken(String accessToken) {
            this.accessToken = accessToken;
            return this;
        }

        /**
         * 动态令牌供应者：每次请求前取当前有效令牌。
         *
         * <p>用于令牌会过期的场景（Performance API 的 OAuth2 令牌 30 分钟过期）。
         * 供应者应自行缓存并在快过期时刷新（参考 {@code PerformanceClient}）。</p>
         */
        public Builder tokenSupplier(java.util.function.Supplier<String> tokenSupplier) {
            this.tokenSupplier = tokenSupplier;
            return this;
        }

        /** Performance API 的 client_id（与 Seller 的 clientId 不是同一套凭据）。 */
        public Builder performanceClientId(String performanceClientId) {
            this.performanceClientId = performanceClientId;
            return this;
        }

        /** Performance API 的 client_secret（与 Seller 的 apiKey 不是同一套凭据）。 */
        public Builder performanceClientSecret(String performanceClientSecret) {
            this.performanceClientSecret = performanceClientSecret;
            return this;
        }

        /** Performance API 地址；设置后优先于 performanceEnvironment。 */
        public Builder performanceBaseUrl(String performanceBaseUrl) {
            this.performanceBaseUrl = performanceBaseUrl;
            return this;
        }

        /** Performance 环境（OZON / LOTMI）。 */
        public Builder performanceEnvironment(OzonEnvironment performanceEnvironment) {
            this.performanceEnvironment = performanceEnvironment;
            return this;
        }

        /** Performance 申请令牌请求的超时（默认 30 秒）。 */
        public Builder performanceTokenCallTimeout(Duration timeout) {
            this.performanceTokenCallTimeout = timeout;
            return this;
        }

        /** Performance 令牌过期前提前刷新的时间（默认 60 秒）。 */
        public Builder performanceTokenRefreshMargin(Duration margin) {
            this.performanceTokenRefreshMargin = margin;
            return this;
        }

        public OzonClientConfig build() {
            boolean oauth = tokenSupplier != null || (accessToken != null && !accessToken.isBlank());
            boolean hasPerf = performanceClientId != null && !performanceClientId.isBlank()
                    && performanceClientSecret != null && !performanceClientSecret.isBlank();
            // 允许只配置 Performance 凭据（只用 Performance 子客户端）；
            // 但若 Seller 与 Performance 都没凭据，仍报缺少 Seller 凭据的错误。
            if (!oauth && !hasPerf) {
                if (clientId == null || clientId.isBlank()) {
                    throw new IllegalStateException("clientId 不能为空（或改用 accessToken 走 OAuth）");
                }
                if (apiKey == null || apiKey.isBlank()) {
                    throw new IllegalStateException("apiKey 不能为空（或改用 accessToken 走 OAuth）");
                }
            }
            return new OzonClientConfig(this);
        }
    }
}
