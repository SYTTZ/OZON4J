package io.github.syttz.ozon4j.test;

/**
 * 一条预置响应：状态码 + 响应体 + Content-Type。
 *
 * <p>同一路径可以预置多条响应，按顺序消费（用于测试重试）。</p>
 */
public final class OzonStub {

    private final int status;
    private final String body;
    private final String contentType;

    OzonStub(int status, String body, String contentType) {
        this.status = status;
        this.body = body;
        this.contentType = contentType;
    }

    public int getStatus() {
        return status;
    }

    public String getBody() {
        return body;
    }

    public String getContentType() {
        return contentType;
    }

    // ------------------------------------------------------------------ 构造快捷方法

    /** 200 + JSON。 */
    public static OzonStub ok(String json) {
        return new OzonStub(200, json, "application/json");
    }

    /** 指定状态码 + JSON。 */
    public static OzonStub json(int status, String json) {
        return new OzonStub(status, json, "application/json");
    }

    /** 200 + 纯文本（例如非法 JSON 测试）。 */
    public static OzonStub text(String body) {
        return new OzonStub(200, body, "text/plain");
    }

    /** 指定状态码 + 纯文本。 */
    public static OzonStub text(int status, String body) {
        return new OzonStub(status, body, "text/plain");
    }

    @Override
    public String toString() {
        return "OzonStub{" + status + ", " + body + "}";
    }
}
