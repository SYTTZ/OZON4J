package io.github.syttz.ozon4j.core.http;

/**
 * HTTP 实现类型。
 *
 * <p>命名统一为「库名 + HTTP」：JDK_HTTP、JODD_HTTP、OK_HTTP、APACHE_HTTP。</p>
 *
 * <p>Apache 只保留 HC5（{@link #APACHE_HTTP}）：HC4 已停止维护，
 * 本项目面向 JDK 17+，没有存量包袱，不必同时维护两套 Apache 实现。</p>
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
     * JDK 自带 {@code java.net.http.HttpClient}：
     * 零第三方依赖，默认实现。
     */
    JDK_HTTP,

    /** Jodd Http：轻量，需引入 {@code org.jodd:jodd-http}。 */
    JODD_HTTP,

    /** OkHttp 4：需引入 {@code com.squareup.okhttp3:okhttp}。 */
    OK_HTTP,

    /** Apache HttpClient 5.x：需引入 {@code org.apache.httpcomponents.client5:httpclient5}。 */
    APACHE_HTTP;

    /**
     * 兼容别名，等同 {@link #APACHE_HTTP}。
     *
     * <p>0.2.1 及更早版本用的是 Maven artifact 里的 {@code httpcomponents} 叫法，
     * 与其它三个「库名 + HTTP」的命名不一致，故改名。
     * 保留此别名以免使用者的旧代码编译失败。</p>
     *
     * @deprecated 用 {@link #APACHE_HTTP} 代替
     */
    @Deprecated
    public static final HttpClientKind HTTP_COMPONENTS = APACHE_HTTP;
}
