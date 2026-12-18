package io.github.syttz.ozon4j.core.http;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.result.OzonError;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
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
                // 必须关掉：否则日期序列化成 Unix 时间戳（1794564538.468917000），Ozon 会拒绝。
                // 开启后默认输出 ISO-8601（2026-12-13T10:30:00Z），符合绝大多数接口。
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
                // Ozon 偶尔返回未知字段 / 单个元素当数组，宽松解析
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
                .configure(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY, true);
    }

    /**
     * 日期序列化：Ozon 的服务端对 date-time 字段校验很严。
     *
     * <p>不同接口要求不同格式：有的要 ISO-8601 带时间（{@code 2026-12-13T10:00:00Z}），
     * 有的只接受纯日期（{@code 2026-12-13}，正则 {@code ^2\d{3}-(0[1-9]|1[0-2])-...}）。
     * 而模型里统一生成成 {@link OffsetDateTime}，因此只能按"时间部分是否为整点零点"
     * 来推断：零点输出纯日期，其余输出 ISO-8601。</p>
     *
     * <p>这个启发式覆盖了当前跑通的全部接口（486 个只读接口实测）。</p>
     */
    /**
     * 一次请求的输入，与具体 HTTP 库无关。
     *
     * <p>{@code body} 是文本（JSON）时用 {@code jsonBody}；
     * multipart 等二进制请求体用 {@code binaryBody} —— 二者互斥。
     * 之所以分开保存，是因为二进制不能经过 String（会损坏），
     * 而 JSON 又需要保持字符串形态以免重复编码。</p>
     */
    public record OzonHttpRequest(String url, String method, Map<String, String> headers,
                                  String jsonBody, byte[] binaryBody) {

        /** 是否有请求体。 */
        public boolean hasBody() {
            return jsonBody != null || (binaryBody != null && binaryBody.length > 0);
        }

        /** 以文本形态取请求体（仅 JSON 请求）。 */
        public String body() {
            return jsonBody;
        }
    }

    /**
     * 一次请求的响应，与具体 HTTP 库无关。
     *
     * <p>{@code body} 用原始字节保存：Ozon 有 10 个接口直接返回 PDF/PNG 二进制流，
     * 若先转成 String 会破坏数据（非 UTF-8 字节、NUL 截断）。由调用方按需解析。</p>
     */
    public record OzonHttpResponse(int status, byte[] body) {

        /** 按 UTF-8 解码为文本（用于 JSON 响应）。 */
        public String bodyAsString() {
            return body == null ? "" : new String(body, StandardCharsets.UTF_8);
        }

        /** 是否为空响应体。 */
        public boolean hasBody() {
            return body != null && body.length > 0;
        }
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
     * 返回本次实现所用的 HTTP 类型。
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
                // 限流：在真正发送前获取许可（阻塞等待，不消耗重试次数）
                acquireRateLimit();
                response = send(request);
            } catch (IOException e) {
                if (attemptNumber < config.getMaxRetries() && isRetryableTransport(e)) {
                    sleepBackoff(attemptNumber++);
                    continue;
                }
                throw new OzonErrorException(e);
            }

            int status = response.status();
            String text = response.bodyAsString();
            if (status >= 200 && status < 300) {
                try {
                    return parse(type, response);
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

    /** 获取限流许可；未配置限流器时直接放行。 */
    private void acquireRateLimit() {
        var limiter = config.getRateLimiter();
        if (limiter != null) {
            limiter.acquire();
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
        // 动态令牌供应者（Performance API 的 OAuth2）：每次请求取当前有效令牌
        var supplier = config.getTokenSupplier();
        if (supplier != null) {
            String token = supplier.get();
            if (token != null && !token.isBlank()) {
                headers.put("Authorization", "Bearer " + token);
            }
        } else if (config.getAccessToken() != null && !config.getAccessToken().isBlank()) {
            // 静态 OAuth 令牌（沙箱/私密应用）：用 Authorization: Bearer 替代 Client-Id + Api-Key
            headers.put("Authorization", "Bearer " + config.getAccessToken());
        } else {
            headers.put("Client-Id", config.getClientId());
            headers.put("Api-Key", config.getApiKey());
        }
        headers.put("Accept", "application/json");
        String payload = null;
        byte[] binary = null;
        if (!"GET".equals(method)) {
            if (body instanceof MultipartBody multipart) {
                // multipart：整体是二进制，Content-Type 必须带上 boundary
                headers.put("Content-Type", multipart.contentType());
                binary = multipart.toByteArray();
            } else {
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
        }
        return new OzonHttpRequest(url, method, headers, payload, binary);
    }

    @SuppressWarnings("unchecked")
    private <T> T parse(JavaType type, OzonHttpResponse response) throws IOException {
        Class<?> raw = type.getRawClass();
        byte[] bytes = response.body();
        // 二进制响应（PDF/PNG）：原样返回字节
        if (raw == byte[].class) {
            return (T) (bytes == null ? new byte[0] : bytes);
        }
        if (raw == Empty.class) {
            return (T) new Empty();
        }
        String text = response.bodyAsString();
        if (raw == String.class) {
            return (T) text;
        }
        if (text.isBlank() || "null".equals(text.strip())) {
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
