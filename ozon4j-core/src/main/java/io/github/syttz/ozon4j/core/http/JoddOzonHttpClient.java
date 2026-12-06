package io.github.syttz.ozon4j.core.http;

import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import jodd.http.HttpRequest;
import jodd.http.HttpResponse;

import java.io.IOException;

/**
 * 基于 Jodd Http 的实现（对应 WxJava 的 {@code JODD_HTTP}）。
 *
 * <p>需自行引入 {@code org.jodd:jodd-http}（本工程设为 provided）。</p>
 */
public final class JoddOzonHttpClient extends AbstractOzonHttpClient
        implements RequestHttp<HttpRequest, Object> {

    private final int timeoutMillis;

    public JoddOzonHttpClient(OzonClientConfig config) {
        super(config);
        this.timeoutMillis = (int) Math.min(Integer.MAX_VALUE, config.getCallTimeout().toMillis());
    }

    @Override
    public HttpClientKind kind() {
        return HttpClientKind.JODD_HTTP;
    }

    @Override
    protected OzonHttpResponse send(OzonHttpRequest request) throws IOException {
        HttpRequest joddRequest = "GET".equals(request.method())
                ? HttpRequest.get(request.url())
                : HttpRequest.post(request.url());
        joddRequest.timeout(timeoutMillis);

        for (var entry : request.headers().entrySet()) {
            joddRequest.header(entry.getKey(), entry.getValue());
        }
        if (request.body() != null) {
            joddRequest.body(request.body());
        }

        try {
            HttpResponse response = joddRequest.send();
            try {
                return new OzonHttpResponse(response.statusCode(), response.bodyText());
            } finally {
                response.close();
            }
        } catch (jodd.http.HttpException e) {
            // Jodd 把连接错误抛成未受检的 HttpException；转成 IOException，
            // 才能被上层的重试/错误分类逻辑识别
            throw new IOException("Jodd 请求失败：" + e.getMessage(), e);
        }
    }

    // ------------------------------------------------------------------ RequestHttp

    @Override
    public HttpClientKind getRequestType() {
        return requestType();
    }

    @Override
    public HttpRequest getRequestHttpClient() {
        // Jodd 是"每请求构造"的模型，没有可复用的客户端对象
        return null;
    }

    @Override
    public Object getRequestHttpProxy() {
        return null;
    }
}
