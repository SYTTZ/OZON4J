package io.github.syttz.ozon4j.core.http;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.result.OzonError;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * HTTP 执行的公共部分：请求体序列化、鉴权头、错误体解析、重试。
 *
 * <p>具体实现（{@link JdkOzonHttpClient} / {@link OkHttpOzonHttpClient}）只需要完成
 * {@link #send(OzonHttpRequest)} 这一件事，其余逻辑都在这里，保证两套实现行为一致。</p>
 *
 * <pre>
 * 一次调用：
 *   构造 OzonHttpRequest（URL / 方法 / 头 / body）
 *     └ send()                 — 由子类实现，同步返回响应
 *          ├ 2xx + JSON       -&gt; 解析成 T 返回
 *          ├ 2xx + 非法 JSON  -&gt; throw OzonErrorException
 *          ├ default/4xx/5xx  -&gt; throw OzonErrorException(OzonError)
 *          └ 429/5xx/网络错误  -&gt; 指数退避重试，仍失败则抛异常
 * </pre>
 */
public abstract class AbstractOzonHttpClient implements OzonHttpClient {

    protected final OzonClientConfig config;
    protected final ObjectMapper mapper;

    protected AbstractOzonHttpClient(OzonClientConfig config) {
        this.config = config;
        this.mapper = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                // Ozon 偶尔返回未知字段 / 单个元素当数组，宽松解析
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
                .configure(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY, true);
    }

    /** 一次请求的输入，与具体 HTTP 库无关。 */
    public record OzonHttpRequest(String url, String method, Map<String, String> headers, String body) {
    }

    /** 一次请求的响应，与具体 HTTP 库无关。 */
    public record OzonHttpResponse(int status, String body) {
    }

    /** 由具体实现完成"真的把请求发出去"，同步阻塞直到拿到响应或抛 {@link IOException}。 */
    protected abstract OzonHttpResponse send(OzonHttpRequest request) throws IOException;

    // ---------------------------------------------------------------- 对外 API

    @Override
    public <T> T post(String path, Object body, Class<T> responseType) throws OzonErrorException {
        return execute(path, "POST", body, responseType);
    }

    @Override
    public Empty post(String path, Object body) throws OzonErrorException {
        return post(path, body, Empty.class);
    }

    @Override
    public String postRaw(String path, Object body) throws OzonErrorException {
        return post(path, body, String.class);
    }

    @Override
    public <T> T get(String path, Class<T> responseType) throws OzonErrorException {
        return execute(path, "GET", null, responseType);
    }

    /**
     * 对应 WxJava {@code RequestHttp.getRequestType()} 的返回值。
     * 注意：基类不实现 {@link RequestHttp}（带具体泛型），否则子类无法再指定自己的 {@code <H,P>}；
     * 各实现类在 {@code getRequestType()} 中直接返回本方法。
     */
    protected HttpClientKind requestType() {
        return kind();
    }

    @Override
    public void setMaxRetryTimes(int maxRetryTimes) {
        config.setMaxRetries(maxRetryTimes);
    }

    @Override
    public int getMaxRetryTimes() {
        return config.getMaxRetries();
    }

    @Override
    public void setRetrySleepMillis(long retrySleepMillis) {
        config.setRetryBaseMillis(retrySleepMillis);
    }

    @Override
    public long getRetrySleepMillis() {
        return config.getRetryBaseMillis();
    }

    @Override
    public void close() {
        cleanup();
    }

    /** 子类释放自己的资源（连接池等）。 */
    protected void cleanup() {
    }

    // ---------------------------------------------------------------- 执行与重试

    private <T> T execute(String path, String method, Object body, Class<T> responseType) throws OzonErrorException {
        JavaType type = TypeFactory.defaultInstance().constructType(responseType);
        OzonHttpRequest request;
        try {
            request = buildRequest(path, method, body);
        } catch (IOException e) {
            throw new OzonErrorException(OzonError.builder()
                    .httpStatus(0).code(-1).message("请求体序列化失败：" + e.getMessage()).build(), e);
        }

        int attemptNumber = 0;
        while (true) {
            OzonHttpResponse response;
            try {
                response = send(request);
            } catch (IOException e) {
                if (attemptNumber < config.getMaxRetries() && isRetryableTransport(e)) {
                    sleepBackoff(attemptNumber++);
                    continue;
                }
                throw new OzonErrorException(e);
            }

            int status = response.status();
            String text = response.body() == null ? "" : response.body();
            if (status >= 200 && status < 300) {
                try {
                    return parse(type, text);
                } catch (Exception e) {
                    throw new OzonErrorException(OzonError.builder()
                            .httpStatus(status)
                            .code(-1)
                            .message("HTTP " + status + " 响应体解析失败：" + e.getMessage())
                            .build(), e);
                }
            }

            OzonError error = OzonError.fromBody(mapper, status, text);
            if (attemptNumber < config.getMaxRetries() && isRetryableStatus(status)) {
                sleepBackoff(attemptNumber++);
                continue;
            }
            throw new OzonErrorException(error);
        }
    }

    private void sleepBackoff(int attemptNumber) {
        long delay = config.getRetryBaseMillis() * (1L << Math.min(attemptNumber, 10));
        if (delay <= 0) {
            return;
        }
        try {
            Thread.sleep(delay);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // ---------------------------------------------------------------- 请求构造与解析

    private OzonHttpRequest buildRequest(String path, String method, Object body) throws IOException {
        String url = config.getBaseUrl() + (path.startsWith("/") ? path : "/" + path);
        Map<String, String> headers = new LinkedHashMap<>();
        headers.put("Client-Id", config.getClientId());
        headers.put("Api-Key", config.getApiKey());
        headers.put("Accept", "application/json");
        String payload = null;
        if (!"GET".equals(method)) {
            headers.put("Content-Type", "application/json");
            if (body == null) {
                // Ozon 有 30 个接口无请求体但要求 POST
                payload = "{}";
            } else if (body instanceof String s) {
                // 兜底调用允许直接传 JSON 字符串
                payload = s;
            } else {
                payload = mapper.writeValueAsString(body);
            }
        }
        return new OzonHttpRequest(url, method, headers, payload);
    }

    @SuppressWarnings("unchecked")
    private <T> T parse(JavaType type, String text) throws IOException {
        Class<?> raw = type.getRawClass();
        if (raw == String.class) {
            return (T) text;
        }
        if (raw == Empty.class) {
            return (T) new Empty();
        }
        if (text == null || text.isBlank() || "null".equals(text.strip())) {
            return null;
        }
        return mapper.readValue(text, type);
    }

    private boolean isRetryableStatus(int status) {
        // 429 限流、5xx 服务端错误可重试；4xx 客户端错误重试没意义
        return status == 429 || status >= 500;
    }

    private boolean isRetryableTransport(Throwable error) {
        String msg = error.getMessage() == null ? "" : error.getMessage().toLowerCase();
        return !(msg.contains("ssl") || msg.contains("certificate"));
    }
}
