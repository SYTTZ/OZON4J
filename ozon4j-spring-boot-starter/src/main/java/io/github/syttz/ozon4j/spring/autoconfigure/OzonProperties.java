package io.github.syttz.ozon4j.spring.autoconfigure;

import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import io.github.syttz.ozon4j.core.config.OzonEnvironment;
import io.github.syttz.ozon4j.core.ratelimit.RateLimitAlgorithm;
import io.github.syttz.ozon4j.core.ratelimit.RateLimitParams;
import io.github.syttz.ozon4j.core.ratelimit.RateLimiter;
import io.github.syttz.ozon4j.core.http.HttpClientKind;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

/**
 * Ozon Seller API 配置，前缀 {@code ozon}。
 *
 * <pre>
 * ozon:
 *   client-id: "123456"
 *   api-key: "xxxxxxxx-xxxx-..."
 *   # 以下都是可选
 *   # 二选一：environment 或 base-url（environment 更直观）
 *   environment: LOTMI        # OZON / LOTMI / SANDBOX
 *   base-url: https://api-seller.ozon.ru
 *   call-timeout: 60s
 *   max-retries: 3
 *   retry-base-millis: 500
 * </pre>
 */
@ConfigurationProperties(prefix = "ozon")
public class OzonProperties {

    /** Ozon 卖家 ID（请求头 Client-Id），必填。 */
    private String clientId;

    /** Ozon API Key（请求头 Api-Key），必填。 */
    private String apiKey;

    /**
     * 预置环境：{@code OZON} / {@code LOTMI}（中国跨境）/ {@code SANDBOX}。
     * 设置后覆盖 {@link #baseUrl}。凭据在生产与 LOTMI 间通用。
     */
    private OzonEnvironment environment;

    /** 网关地址，默认 https://api-seller.ozon.ru；设置了 environment 时以环境地址为准。 */
    private String baseUrl = OzonClientConfig.DEFAULT_BASE_URL;

    /** 实际生效的 baseUrl（environment 优先）。 */
    public String resolveBaseUrl() {
        return environment != null ? environment.url() : baseUrl;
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

    public OzonEnvironment getEnvironment() {
        return environment;
    }

    public void setEnvironment(OzonEnvironment environment) {
        this.environment = environment;
    }

    /** 单次调用超时，默认 60 秒。 */
    private Duration callTimeout = Duration.ofSeconds(60);

    /**
     * 限流速率（每秒请求数）。默认 0 = 不限流。
     *
     * <p>实测 LOTMI 安全速率约 20 req/s。设为 20 可避免触发 429。</p>
     */
    private int rateLimitPerSecond = 0;

    /** 限流算法，默认 TOKEN_BUCKET（允许突发）；仅 {@code rateLimitPerSecond > 0} 时生效。 */
    private RateLimitAlgorithm rateLimitAlgorithm = RateLimitAlgorithm.TOKEN_BUCKET;

    /** 令牌桶容量（可突发数量），默认 1。 */
    private int rateLimitBurst = 1;

    /** 重试次数，只对 429/5xx/网络错误生效，默认 0（不重试）。 */
    private int maxRetries = 0;

    /** 指数退避基准毫秒数，第 n 次重试等待 retryBaseMillis * 2^n。 */
    private long retryBaseMillis = 500;

    /**
     * HTTP 实现：默认 JDK_HTTP（零第三方依赖）；OK_HTTP 需要额外引入 okhttp。
     * name 显式指定为 http-client：Boot 对连续多个大写开头的字段名猜不出 kebab 形式。
     */
    private HttpClientKind httpClientKind = HttpClientKind.JDK_HTTP;

    // ------------------------------------------------------------ Performance（营销/广告）
    // 与 Seller 的 clientId/apiKey 是两套独立凭据；一起放进同一个 OzonClient。

    /** Performance API 的 client_id（卖家后台 → 设置 → API 密钥 → Performance）。 */
    private String performanceClientId;

    /** Performance API 的 client_secret。 */
    private String performanceClientSecret;

    /** Performance 地址（默认按 performanceEnvironment 解析）。 */
    private String performanceBaseUrl;

    /** Performance 环境：OZON（默认）/ LOTMI。 */
    private OzonEnvironment performanceEnvironment;

    /**
     * 别名 setter：让 {@code ozon.http-client} 与 {@code ozon.http-client-kind} 都能绑定。
     *
     * <p>Boot 3 对字段上的 {@code @Name} 不生效，因此用显式别名方法兜住常见的短写法。</p>
     */
    public void setHttpClient(HttpClientKind httpClientKind) {
        // Boot 宽松绑定会先 setter(null)，此处不兜底默认值
        this.httpClientKind = httpClientKind;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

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
        // 注意：这里不能把 null 转成默认值。Boot 3 的宽松绑定会先调 setter(null) 再调真正的值，
        // 提前兜底会把 ozon.http-client=OK_HTTP 覆盖掉
        this.httpClientKind = httpClientKind;
    }

    public String getPerformanceClientId() {
        return performanceClientId;
    }

    public void setPerformanceClientId(String performanceClientId) {
        this.performanceClientId = performanceClientId;
    }

    public String getPerformanceClientSecret() {
        return performanceClientSecret;
    }

    public void setPerformanceClientSecret(String performanceClientSecret) {
        this.performanceClientSecret = performanceClientSecret;
    }

    public String getPerformanceBaseUrl() {
        return performanceBaseUrl;
    }

    public void setPerformanceBaseUrl(String performanceBaseUrl) {
        this.performanceBaseUrl = performanceBaseUrl;
    }

    public OzonEnvironment getPerformanceEnvironment() {
        return performanceEnvironment;
    }

    public void setPerformanceEnvironment(OzonEnvironment performanceEnvironment) {
        this.performanceEnvironment = performanceEnvironment;
    }

    /** 转成 core 的配置；使用配置里指定的 HTTP 实现。 */
    public OzonClientConfig toClientConfig() {
        return OzonClientConfig.builder()
                .clientId(clientId)
                .apiKey(apiKey)
                .baseUrl(resolveBaseUrl())
                .callTimeout(callTimeout)
                .maxRetries(maxRetries)
                .retryBaseMillis(retryBaseMillis)
                .httpClientKind(httpClientKind == null ? HttpClientKind.JDK_HTTP : httpClientKind)
                .rateLimit(rateLimiter())
                .performanceClientId(performanceClientId)
                .performanceClientSecret(performanceClientSecret)
                .performanceBaseUrl(performanceBaseUrl)
                .performanceEnvironment(performanceEnvironment)
                .build();
    }

    /** 按配置构建限流器；未设置速率返回 null（不限流）。 */
    private RateLimiter rateLimiter() {
        if (rateLimitPerSecond <= 0) {
            return null;
        }
        var params = RateLimitParams.builder().burst(Math.max(1, rateLimitBurst)).build();
        return RateLimiter.create(rateLimitAlgorithm, rateLimitPerSecond, params);
    }
}
