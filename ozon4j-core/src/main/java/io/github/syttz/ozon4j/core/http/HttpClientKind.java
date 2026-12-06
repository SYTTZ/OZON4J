package io.github.syttz.ozon4j.core.http;

/**
 * HTTP 实现类型，与 WxJava 的 {@code HttpClientType} 一一对应。
 *
 * <pre>
 * new OzonClientImpl(OzonClientConfig.builder()
 *         .clientId("...").apiKey("...")
 *         .httpClientKind(HttpClientKind.JODD_HTTP)   // 默认 JDK_HTTP
 *         .build());
 * </pre>
 */
public enum HttpClientKind {

    /**
     * JDK 自带 {@code java.net.http.HttpClient}（ozon4j 额外提供，WxJava 没有）：
     * 零第三方依赖，默认实现。
     */
    JDK_HTTP,

    /** Jodd Http（对应 WxJava 的 {@code JODD_HTTP}）：轻量，需引入 {@code org.jodd:jodd-http}。 */
    JODD_HTTP,

    /** Apache HttpClient 4.x（对应 WxJava 的 {@code APACHE_HTTP}）：需引入 {@code org.apache.httpcomponents:httpclient}。 */
    APACHE_HTTP,

    /** OkHttp 4（对应 WxJava 的 {@code OK_HTTP}）：需引入 {@code com.squareup.okhttp3:okhttp}。 */
    OK_HTTP,

    /** Apache HttpClient 5.x（对应 WxJava 的 {@code HTTP_COMPONENTS}）：需引入 {@code org.apache.httpcomponents.client5:httpclient5}。 */
    HTTP_COMPONENTS
}
