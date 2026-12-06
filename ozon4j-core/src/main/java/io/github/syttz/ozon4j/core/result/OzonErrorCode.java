package io.github.syttz.ozon4j.core.result;

import java.util.Arrays;

/**
 * Ozon 错误码（对齐 WxJava 的 {@code WxMpErrorMsgEnum} / {@code WxCpErrorMsgEnum} 的做法）。
 *
 * <p>Ozon 的 {@code code} 采用 gRPC 状态码语义（数字），部分接口返回等价的字符串名
 * （例如 429 的官方示例是 {@code "RESOURCE_EXHAUSTED"}）。本枚举同时支持按数字和按名称查找。</p>
 *
 * <pre>
 * try {
 *     client.reportApi().reportList(request);
 * } catch (OzonErrorException e) {
 *     switch (e.getError().getErrorCode()) {
 *         case RESOURCE_EXHAUSTED -&gt; log.warn("限流：{}", e.getCode());
 *         case INVALID_ARGUMENT  -&gt; log.warn("参数错误");
 *         default -&gt; throw e;
 *     }
 * }
 * </pre>
 */
public enum OzonErrorCode {

    /** 未设置或无法识别（{@code -1}，对应 SDK 里"未知错误"）。 */
    UNSUPPORTED(-1, "UNSUPPORTED", "未知或未支持的错误码"),

    OK(0, "OK", "成功"),
    CANCELLED(1, "CANCELLED", "操作被取消，通常是调用方主动中止"),
    UNKNOWN(2, "UNKNOWN", "服务端未知错误"),
    INVALID_ARGUMENT(3, "INVALID_ARGUMENT", "参数错误：字段缺失、格式不对或取值越界"),
    DEADLINE_EXCEEDED(4, "DEADLINE_EXCEEDED", "请求超时，可稍后重试"),
    NOT_FOUND(5, "NOT_FOUND", "请求的资源不存在"),
    ALREADY_EXISTS(6, "ALREADY_EXISTS", "资源已存在，不能重复创建"),
    PERMISSION_DENIED(7, "PERMISSION_DENIED", "无权限：Api-Key 没有该方法的权限"),
    RESOURCE_EXHAUSTED(8, "RESOURCE_EXHAUSTED", "超出配额/限流，需等待后重试"),
    FAILED_PRECONDITION(9, "FAILED_PRECONDITION", "当前状态不满足操作条件（例如订单状态不允许取消）"),
    ABORTED(10, "ABORTED", "操作被中止，通常是并发冲突"),
    OUT_OF_RANGE(11, "OUT_OF_RANGE", "参数超出允许范围"),
    UNIMPLEMENTED(12, "UNIMPLEMENTED", "服务端未实现该方法"),
    INTERNAL(13, "INTERNAL", "服务端内部错误"),
    UNAVAILABLE(14, "UNAVAILABLE", "服务暂不可用，可重试"),
    DATA_LOSS(15, "DATA_LOSS", "数据丢失或不可恢复的错误"),
    UNAUTHENTICATED(16, "UNAUTHENTICATED", "未认证：Client-Id 或 Api-Key 无效");

    private final int code;
    private final String codeName;
    private final String message;

    OzonErrorCode(int code, String codeName, String message) {
        this.code = code;
        this.codeName = codeName;
        this.message = message;
    }

    /** 数字错误码（gRPC 语义）。 */
    public int getCode() {
        return code;
    }

    /** 文档/响应里出现的字符串名，例如 {@code RESOURCE_EXHAUSTED}。 */
    public String getCodeName() {
        return codeName;
    }

    /** 中文说明。 */
    public String getMessage() {
        return message;
    }

    /** 是否属于"可以原样重试"的错误（超时、限流、服务不可用）。 */
    public boolean isRetryable() {
        return this == DEADLINE_EXCEEDED || this == RESOURCE_EXHAUSTED || this == UNAVAILABLE || this == ABORTED;
    }

    /** 按数字查找；找不到返回 {@link #UNSUPPORTED}。 */
    public static OzonErrorCode fromCode(int code) {
        for (OzonErrorCode value : values()) {
            if (value.code == code) {
                return value;
            }
        }
        return UNSUPPORTED;
    }

    /** 按字符串名查找（忽略大小写和连字符，兼容 {@code RESOURCE-EXHAUSTED}）；找不到返回 {@link #UNSUPPORTED}。 */
    public static OzonErrorCode fromCodeName(String codeName) {
        if (codeName == null || codeName.isBlank()) {
            return UNSUPPORTED;
        }
        String normalized = codeName.trim().replace('-', '_').toUpperCase(java.util.Locale.ROOT);
        return Arrays.stream(values())
                .filter(v -> v.codeName.equals(normalized))
                .findFirst()
                .orElse(UNSUPPORTED);
    }
}
