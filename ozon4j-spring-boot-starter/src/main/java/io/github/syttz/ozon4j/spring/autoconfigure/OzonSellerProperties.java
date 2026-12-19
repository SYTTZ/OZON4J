package io.github.syttz.ozon4j.spring.autoconfigure;

import io.github.syttz.ozon4j.core.config.OzonEnvironment;

/**
 * Ozon Seller API 的配置子部分（前缀 {@code ozon.seller}）。
 *
 * <pre>
 * ozon:
 *   seller:
 *     client-id: "123456"            # 必填，请求头 Client-Id
 *     api-key: "xxxxxxxx-xxxx"       # 必填，请求头 Api-Key
 *     environment: LOTMI             # OZON | LOTMI | SANDBOX
 *     base-url: https://api-seller.ozon.ru
 * </pre>
 *
 * <p>与 {@code ozon.performance.*} 平级：两个子部分各自配置、互不干扰。</p>
 */
public class OzonSellerProperties {

    /** Ozon 卖家 ID（请求头 Client-Id），必填。 */
    private String clientId;

    /** Ozon API Key（请求头 Api-Key），必填。 */
    private String apiKey;

    /**
     * 预置环境：{@code OZON} / {@code LOTMI}（中国跨境）/ {@code SANDBOX}。
     * 设置后覆盖 {@code baseUrl}。凭据在生产与 LOTMI 间通用。
     */
    private OzonEnvironment environment;

    /** 网关地址，默认 https://api-seller.ozon.ru；设置了 environment 时以环境地址为准。 */
    private String baseUrl = "https://api-seller.ozon.ru";

    /** 单个调用超时，默认 60 秒（null 时用默认值）。 */
    private java.time.Duration callTimeout;

    /** 失败重试次数（429/5xx/网络错误），null 时用默认值。 */
    private Integer maxRetries;

    /** 指数退避基准毫秒，null 时用默认值。 */
    private Long retryBaseMillis;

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

    public OzonEnvironment getEnvironment() {
        return environment;
    }

    public void setEnvironment(OzonEnvironment environment) {
        this.environment = environment;
    }

    public String getBaseUrl() {
        return baseUrl;
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public java.time.Duration getCallTimeout() {
        return callTimeout;
    }

    public void setCallTimeout(java.time.Duration callTimeout) {
        this.callTimeout = callTimeout;
    }

    public Integer getMaxRetries() {
        return maxRetries;
    }

    public void setMaxRetries(Integer maxRetries) {
        this.maxRetries = maxRetries;
    }

    public Long getRetryBaseMillis() {
        return retryBaseMillis;
    }

    public void setRetryBaseMillis(Long retryBaseMillis) {
        this.retryBaseMillis = retryBaseMillis;
    }

    /** 实际生效的 baseUrl（environment 优先）。 */
    public String resolveBaseUrl() {
        return environment != null ? environment.url() : baseUrl;
    }
}
