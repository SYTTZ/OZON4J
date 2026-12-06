package io.github.syttz.ozon4j.core.http;

import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import jodd.http.HttpRequest;
import jodd.http.HttpResponse;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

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

        // Jodd 的 body(byte[], charset) 会把 charset 拼进 Content-Type，
        // 因此二进制请求体设完后用 contentType() 整条覆盖回去（含 multipart 的 boundary）。
        if (request.binaryBody() != null) {
            joddRequest.body(request.binaryBody(), StandardCharsets.ISO_8859_1.name());
        } else if (request.body() != null) {
            joddRequest.body(request.body());
        }
        for (var entry : request.headers().entrySet()) {
            joddRequest.header(entry.getKey(), entry.getValue());
        }
        if (request.binaryBody() != null) {
            String contentType = request.headers().get("Content-Type");
            if (contentType != null) {
                joddRequest.contentType(contentType);
            }
        }

        try {
            HttpResponse response = joddRequest.send();
            try {
                byte[] bytes = response.bodyBytes();
                return new OzonHttpResponse(response.statusCode(), bytes == null ? new byte[0] : bytes);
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
