package io.github.syttz.ozon4j.spring.autoconfigure;

import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import io.github.syttz.ozon4j.core.config.OzonEnvironment;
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
 *   environment: LOTMI        # PRODUCTION / LOTMI / SANDBOX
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
     * 预置环境：{@code PRODUCTION} / {@code LOTMI}（中国跨境）/ {@code SANDBOX}。
     * 设置后覆盖 {@link #baseUrl}。LOTMI 的凭据需在 LOTMI 卖家后台单独申请。
     */
    private OzonEnvironment environment;

    /** 网关地址，默认 https://api-seller.ozon.ru；设置了 environment 时以环境地址为准。 */
    private String baseUrl = OzonClientConfig.DEFAULT_BASE_URL;

    /** 实际生效的 baseUrl（environment 优先）。 */
    public String resolveBaseUrl() {
        return environment != null ? environment.url() : baseUrl;
    }

    public OzonEnvironment getEnvironment() {
        return environment;
    }

    public void setEnvironment(OzonEnvironment environment) {
        this.environment = environment;
    }

    /** 单次调用超时，默认 60 秒。 */
    private Duration callTimeout = Duration.ofSeconds(60);

    /** 重试次数，只对 429/5xx/网络错误生效，默认 0（不重试）。 */
    private int maxRetries = 0;

    /** 指数退避基准毫秒数，第 n 次重试等待 retryBaseMillis * 2^n。 */
    private long retryBaseMillis = 500;

    /**
     * HTTP 实现：默认 JDK_HTTP（零第三方依赖）；OK_HTTP 需要额外引入 okhttp。
     * name 显式指定为 http-client：Boot 对连续多个大写开头的字段名猜不出 kebab 形式。
     */
    private HttpClientKind httpClientKind = HttpClientKind.JDK_HTTP;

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
                .build();
    }
}
