package io.github.syttz.ozon4j.core.http;

/**
 * HTTP 实现类型，与 WxJava 的 {@code HttpClientType} 对应。
 *
 * <p>差异：WxJava 同时提供 {@code APACHE_HTTP}（HC4）与 {@code HTTP_COMPONENTS}（HC5），
 * 是因为它需要照顾 2016 年以来的存量用户。ozon4j 是新项目（JDK 17+），
 * 没有存量包袱，因此只保留 HC5，避免同时维护两套 Apache 实现。</p>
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

    /** OkHttp 4（对应 WxJava 的 {@code OK_HTTP}）：需引入 {@code com.squareup.okhttp3:okhttp}。 */
    OK_HTTP,

    /** Apache HttpClient 5.x（对应 WxJava 的 {@code HTTP_COMPONENTS}）：需引入 {@code org.apache.httpcomponents.client5:httpclient5}。 */
    HTTP_COMPONENTS
}
