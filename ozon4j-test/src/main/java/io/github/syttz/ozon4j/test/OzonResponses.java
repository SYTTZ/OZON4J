package io.github.syttz.ozon4j.test;

/**
 * 常用的 Ozon 响应样本，取自官方文档里的真实示例。
 *
 * <p>Ozon 的错误体有几种不同形态，这里都覆盖了，方便在测试里直接复用：</p>
 * <ul>
 *   <li>{@code rpcStatus}：数字 {@code code}（如 {@code 3}）</li>
 *   <li>429 官方示例：字符串 {@code code}（{@code "RESOURCE_EXHAUSTED"}）</li>
 *   <li>只有 {@code message} 的错误体</li>
 * </ul>
 */
public final class OzonResponses {

    private OzonResponses() {
    }

    // ------------------------------------------------------------------ 成功

    /** 卖家信息（对应 {@code /v1/seller/info}）。 */
    public static String sellerInfo() {
        return """
                {
                  "company": {
                    "name": "ACME",
                    "country": "Россия",
                    "currency": "RUB",
                    "inn": "7700000000"
                  },
                  "rating": [
                    {"name": "Confirmation percentage", "status": "OK", "current_value": {"real_value": 98.5}}
                  ]
                }
                """;
    }

    /** 空对象成功响应（Ozon 很多操作类接口返回空体）。 */
    public static String empty() {
        return "{}";
    }

    // ------------------------------------------------------------------ 错误

    /** 参数错误：数字 code（{@code rpcStatus} 形态）。 */
    public static String invalidArgument(String message) {
        return "{\"code\":3,\"message\":\"" + escape(message) + "\",\"details\":[]}";
    }

    /** 未找到（code=5）。 */
    public static String notFound(String what) {
        return "{\"code\":5,\"message\":\"" + escape(what) + " not found\",\"details\":[]}";
    }

    /** 限流：429 的官方示例，注意 code 是<b>字符串</b>。 */
    public static String rateLimited() {
        return "{\"code\":\"RESOURCE_EXHAUSTED\",\"message\":\"You have reached operation items limits. Retry after 120 seconds. Remaining 10 items\"}";
    }

    /** 限流：数字 code=8 的变体。 */
    public static String rateLimitedNumeric() {
        return "{\"code\":8,\"message\":\"resource exhausted\",\"details\":[]}";
    }

    /** 只有 message 的错误体（没有 code）。 */
    public static String messageOnly(String message) {
        return "{\"message\":\"" + escape(message) + "\"}";
    }

    /** 500 服务端错误。 */
    public static String internal(String message) {
        return "{\"code\":13,\"message\":\"" + escape(message) + "\",\"details\":[]}";
    }

    /** 带 protobuf Any 内联详情的错误（DeliveryCheckout 形态）。 */
    public static String withInlineDetails() {
        return """
                {
                  "code": 3,
                  "message": "Delivery is not available for this user",
                  "details": [
                    {
                      "@type": "type.googleapis.com/error.ErrorInfo",
                      "code": "USER_DELIVERY_UNAVAILABLE",
                      "message": "Delivery is not available for this user"
                    }
                  ]
                }
                """;
    }

    // ------------------------------------------------------------------ 异常形态

    /** 合法状态码但响应体不是 JSON（用于测试解析失败）。 */
    public static String notJson() {
        return "<html><body>gateway error</body></html>";
    }

    private static String escape(String s) {
        return s == null ? "" : s.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
