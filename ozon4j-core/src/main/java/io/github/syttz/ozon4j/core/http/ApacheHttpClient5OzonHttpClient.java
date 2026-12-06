package io.github.syttz.ozon4j.core.http;

import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.classic.methods.HttpPost;
import org.apache.hc.client5.http.config.ConnectionConfig;
import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManagerBuilder;
import org.apache.hc.core5.http.ClassicHttpRequest;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.apache.hc.core5.http.io.entity.StringEntity;
import org.apache.hc.core5.util.Timeout;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;

/**
 * 基于 Apache HttpClient 5 的实现（对应 WxJava 的 {@code HTTP_COMPONENTS}）。
 *
 * <p>适用场景：企业项目已统一使用 Apache HttpClient 管理代理、连接池、TLS 时，
 * 直接复用同一套基础设施，而不是再引入一套 HTTP 栈。</p>
 *
 * <p>与 OkHttp 实现同样通过反射加载：未引入 {@code httpclient5} 且不选择本实现时，
 * 不会触发类加载。</p>
 */
public final class ApacheHttpClient5OzonHttpClient extends AbstractOzonHttpClient
        implements RequestHttp<CloseableHttpClient, org.apache.hc.core5.http.HttpHost> {

    private final CloseableHttpClient httpClient;
    private final boolean ownsClient;

    public ApacheHttpClient5OzonHttpClient(OzonClientConfig config) {
        this(config, null);
    }

    /**
     * @param externalClient 外部提供的 CloseableHttpClient（可自带代理连接池、认证策略）；
     *                       为 null 时按 config 自建
     */
    public ApacheHttpClient5OzonHttpClient(OzonClientConfig config, CloseableHttpClient externalClient) {
        super(config);
        this.ownsClient = externalClient == null;
        this.httpClient = ownsClient ? build(config) : externalClient;
    }

    private static CloseableHttpClient build(OzonClientConfig config) {
        Timeout timeout = Timeout.of(config.getCallTimeout());
        var connectionManager = PoolingHttpClientConnectionManagerBuilder.create()
                .setDefaultConnectionConfig(ConnectionConfig.custom().setConnectTimeout(timeout).build())
                .build();
        RequestConfig requestConfig = RequestConfig.custom()
                .setConnectionRequestTimeout(timeout)
                .setResponseTimeout(timeout)
                .build();
        return HttpClients.custom()
                .setConnectionManager(connectionManager)
                .setDefaultRequestConfig(requestConfig)
                // 关键：关闭 HC5 自带的自动重试。否则 429/5xx 会被 HC5 自己重发，
                // 与 AbstractOzonHttpClient 的重试叠加，实际请求次数与日志都对不上。
                // 重试统一由上层按 config.maxRetries 控制。
                .disableAutomaticRetries()
                .build();
    }

    @Override
    public HttpClientKind kind() {
        return HttpClientKind.HTTP_COMPONENTS;
    }

    @Override
    protected OzonHttpResponse send(OzonHttpRequest request) throws IOException {
        ClassicHttpRequest httpRequest = buildHttpRequest(request);
        // Content-Type 由 StringEntity 自己带上；其余头（Client-Id / Api-Key / Accept）原样透传
        request.headers().forEach((name, value) -> {
            if (!"Content-Type".equalsIgnoreCase(name)) {
                httpRequest.addHeader(name, value);
            }
        });
        // execute 会把响应体读完交给回调，避免连接泄漏
        return httpClient.execute(httpRequest, response -> new OzonHttpResponse(
                response.getCode(),
                response.getEntity() == null ? new byte[0] : EntityUtils.toByteArray(response.getEntity())));
    }

    private static ClassicHttpRequest buildHttpRequest(OzonHttpRequest request) {
        if ("GET".equals(request.method())) {
            return new HttpGet(request.url());
        }
        HttpPost post = new HttpPost(request.url());
        if (request.binaryBody() != null) {
            // multipart：Content-Type 由请求头提供（含 boundary），这里不要覆盖
            post.setEntity(new org.apache.hc.core5.http.io.entity.ByteArrayEntity(
                    request.binaryBody(), org.apache.hc.core5.http.ContentType.parse(
                    request.headers().getOrDefault("Content-Type", "application/octet-stream"))));
        } else {
            String payload = request.body() == null ? "{}" : request.body();
            post.setEntity(new StringEntity(payload, ContentType.APPLICATION_JSON));
        }
        return post;
    }

    // ------------------------------------------------------------------ RequestHttp

    @Override
    public HttpClientKind getRequestType() {
        return requestType();
    }

    @Override
    public CloseableHttpClient getRequestHttpClient() {
        return httpClient;
    }

    @Override
    public org.apache.hc.core5.http.HttpHost getRequestHttpProxy() {
        return null;
    }

    @Override
    protected void cleanup() {
        if (ownsClient) {
            try {
                httpClient.close();
            } catch (IOException e) {
                throw new UncheckedIOException("关闭 Apache HttpClient 失败", e);
            }
        }
    }
}
