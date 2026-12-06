package io.github.syttz.ozon4j.core.http;

import io.github.syttz.ozon4j.core.config.OzonClientConfig;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * 基于 JDK {@code java.net.http.HttpClient} 的实现（默认）。
 *
 * <p>选择它作为默认实现的原因：</p>
 * <ul>
 *   <li>零第三方依赖：不引入 OkHttp 也就不会带进 kotlin-stdlib；</li>
 *   <li>HTTP/2、连接池、超时都是 JDK 自带能力；</li>
 *   <li>同步阻塞调用（{@code send}），与 WxJava 的 {@code RequestExecutor} 语义一致。</li>
 * </ul>
 */
public final class JdkOzonHttpClient extends AbstractOzonHttpClient
        implements RequestHttp<java.net.http.HttpClient, java.net.ProxySelector> {

    private final java.net.http.HttpClient httpClient;

    public JdkOzonHttpClient(OzonClientConfig config) {
        this(config, null);
    }

    /**
     * @param externalClient 外部提供的 HttpClient（可自定义代理、executor、SSLContext）；
     *                       为 null 时按 config 自建
     */
    public JdkOzonHttpClient(OzonClientConfig config, java.net.http.HttpClient externalClient) {
        super(config);
        this.httpClient = externalClient != null
                ? externalClient
                : java.net.http.HttpClient.newBuilder()
                        .connectTimeout(config.getCallTimeout())
                        .followRedirects(java.net.http.HttpClient.Redirect.NEVER)
                        .build();
    }

    @Override
    public HttpClientKind kind() {
        return HttpClientKind.JDK_HTTP;
    }

    // ------------------------------------------------------------------ RequestHttp

    @Override
    public HttpClientKind getRequestType() {
        return requestType();
    }

    @Override
    public java.net.http.HttpClient getRequestHttpClient() {
        return httpClient;
    }

    @Override
    public java.net.ProxySelector getRequestHttpProxy() {
        // JDK HttpClient 的 proxy() 返回 Optional
        return httpClient.proxy().orElse(null);
    }

    @Override
    protected OzonHttpResponse send(OzonHttpRequest request) throws IOException {
        HttpRequest.Builder builder;
        try {
            builder = HttpRequest.newBuilder(URI.create(request.url()));
        } catch (IllegalArgumentException e) {
            throw new IOException("非法 URL：" + request.url(), e);
        }
        builder.timeout(config.getCallTimeout());
        request.headers().forEach(builder::header);
        HttpRequest.BodyPublisher publisher;
        if (request.binaryBody() != null) {
            publisher = HttpRequest.BodyPublishers.ofByteArray(request.binaryBody());
        } else if (request.body() == null) {
            publisher = HttpRequest.BodyPublishers.noBody();
        } else {
            publisher = HttpRequest.BodyPublishers.ofString(request.body());
        }
        builder.method(request.method(), publisher);

        try {
            // 用字节读取：二进制接口（PDF/PNG）不能被字符串化
            HttpResponse<byte[]> response = httpClient.send(builder.build(), HttpResponse.BodyHandlers.ofByteArray());
            return new OzonHttpResponse(response.statusCode(), response.body());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException("请求被中断", e);
        }
    }
}
