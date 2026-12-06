package io.github.syttz.ozon4j.core.http;

import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

import java.io.IOException;

/**
 * 基于 OkHttp 4 的实现（可选）。
 *
 * <p>为什么设成可选：OkHttp 4 本身是 Kotlin 写的，会传递引入 {@code kotlin-stdlib}。
 * 只有需要复用企业已有代理 / 拦截器 / 连接池配置时才需要它，否则用默认的
 * {@link JdkOzonHttpClient} 即可。</p>
 */
public final class OkHttpOzonHttpClient extends AbstractOzonHttpClient
        implements RequestHttp<OkHttpClient, java.net.Proxy> {

    private static final MediaType JSON = MediaType.get("application/json; charset=utf-8");

    private final OkHttpClient httpClient;
    private final boolean ownsClient;

    public OkHttpOzonHttpClient(OzonClientConfig config) {
        this(config, null);
    }

    /**
     * @param externalClient 外部提供的 OkHttpClient（自定义代理/拦截器）；
     *                       为 null 时按 config 自建
     */
    public OkHttpOzonHttpClient(OzonClientConfig config, OkHttpClient externalClient) {
        super(config);
        this.ownsClient = externalClient == null;
        this.httpClient = ownsClient
                ? new OkHttpClient.Builder().callTimeout(config.getCallTimeout()).build()
                : externalClient;
    }

    @Override
    public HttpClientKind kind() {
        return HttpClientKind.OK_HTTP;
    }

    @Override
    protected OzonHttpResponse send(OzonHttpRequest request) throws IOException {
        Request.Builder builder = new Request.Builder().url(request.url());
        Headers.Builder headers = new Headers.Builder();
        request.headers().forEach(headers::add);
        builder.headers(headers.build());

        if ("GET".equals(request.method())) {
            builder.get();
        } else {
            if (request.binaryBody() != null) {
                // multipart：Content-Type 头里已有 boundary，这里只给字节
                String ct = request.headers().get("Content-Type");
                builder.post(RequestBody.create(request.binaryBody(),
                        ct == null ? JSON : okhttp3.MediaType.parse(ct)));
            } else {
                String payload = request.body() == null ? "{}" : request.body();
                builder.post(RequestBody.create(payload, JSON));
            }
        }

        try (Response response = httpClient.newCall(builder.build()).execute()) {
            ResponseBody body = response.body();
            return new OzonHttpResponse(response.code(), body == null ? new byte[0] : body.bytes());
        }
    }

    // ------------------------------------------------------------------ RequestHttp

    @Override
    public HttpClientKind getRequestType() {
        return requestType();
    }

    @Override
    public OkHttpClient getRequestHttpClient() {
        return httpClient;
    }

    /** OkHttp 的代理配置在 builder 上，运行期从客户端读取不可靠，返回 null。 */
    @Override
    public java.net.Proxy getRequestHttpProxy() {
        return httpClient.proxy();
    }

    @Override
    protected void cleanup() {
        if (ownsClient) {
            httpClient.dispatcher().executorService().shutdown();
            httpClient.connectionPool().evictAll();
        }
    }
}
