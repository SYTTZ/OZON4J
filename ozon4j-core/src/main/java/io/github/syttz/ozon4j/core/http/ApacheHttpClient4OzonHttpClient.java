package io.github.syttz.ozon4j.core.http;

import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import org.apache.http.HttpHost;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.entity.ContentType;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;

/**
 * 基于 Apache HttpClient 4.x 的实现（对应 WxJava 的 {@code APACHE_HTTP}）。
 *
 * <p>面向仍在使用 HC4 的存量项目，需自行引入 {@code org.apache.httpcomponents:httpclient}（provided）。</p>
 */
public final class ApacheHttpClient4OzonHttpClient extends AbstractOzonHttpClient
        implements RequestHttp<CloseableHttpClient, HttpHost> {

    private final CloseableHttpClient httpClient;
    private final boolean ownsClient;

    public ApacheHttpClient4OzonHttpClient(OzonClientConfig config) {
        this(config, null);
    }

    public ApacheHttpClient4OzonHttpClient(OzonClientConfig config, CloseableHttpClient externalClient) {
        super(config);
        this.ownsClient = externalClient == null;
        this.httpClient = ownsClient ? build(config) : externalClient;
    }

    private static CloseableHttpClient build(OzonClientConfig config) {
        int timeout = (int) Math.min(Integer.MAX_VALUE, config.getCallTimeout().toMillis());
        RequestConfig requestConfig = RequestConfig.custom()
                .setConnectTimeout(timeout)
                .setConnectionRequestTimeout(timeout)
                .setSocketTimeout(timeout)
                .build();
        return HttpClients.custom()
                .setDefaultRequestConfig(requestConfig)
                // 与 HC5 实现一致：关闭 HC4 自带重试，避免与 SDK 重试叠加
                .disableAutomaticRetries()
                .build();
    }

    @Override
    public HttpClientKind kind() {
        return HttpClientKind.APACHE_HTTP;
    }

    @Override
    protected OzonHttpResponse send(OzonHttpRequest request) throws IOException {
        HttpUriRequest httpRequest = buildHttpRequest(request);
        for (var entry : request.headers().entrySet()) {
            if (!"Content-Type".equalsIgnoreCase(entry.getKey())) {
                httpRequest.addHeader(entry.getKey(), entry.getValue());
            }
        }
        try (CloseableHttpResponse response = httpClient.execute(httpRequest)) {
            int status = response.getStatusLine().getStatusCode();
            String body = response.getEntity() == null
                    ? ""
                    : EntityUtils.toString(response.getEntity(), StandardCharsets.UTF_8);
            return new OzonHttpResponse(status, body);
        }
    }

    private static HttpUriRequest buildHttpRequest(OzonHttpRequest request) {
        if ("GET".equals(request.method())) {
            return new HttpGet(request.url());
        }
        HttpPost post = new HttpPost(request.url());
        String payload = request.body() == null ? "{}" : request.body();
        post.setEntity(new StringEntity(payload, ContentType.APPLICATION_JSON));
        return post;
    }

    @Override
    protected void cleanup() {
        if (ownsClient) {
            try {
                httpClient.close();
            } catch (IOException e) {
                throw new UncheckedIOException("关闭 Apache HttpClient 4 失败", e);
            }
        }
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
    public HttpHost getRequestHttpProxy() {
        return null;
    }
}
