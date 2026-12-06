package io.github.syttz.ozon4j.model.notification;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 错误类型: - {@code REQUEST_ERROR} 没有连接 URL 地址; - {@code REQUEST_TIMEOUT}  过了请求等待时间; - {@code SERVER_FAULT} 服务返回了内部错误; - {@code STATUS_CODE_NOT_OK}  HTTP 状态的答案不是 {@code 200}; - {@code EMPTY_BODY} 答案的体格空或没有; - {@code INVALID_BODY} 答案的体格式不正确; - {@code INVALID_JSON} 错误在解读或验证 JSON数据时; - 服务返回了答案的身体不按模板; - 答案的 {@code WRONG_RESULT_TIME_FIELD}  设置是不正确的.
 */
public enum Notificationv1CheckNotificationResponseErrorTypeEnum {

    REQUEST_ERROR("REQUEST_ERROR"),
    REQUEST_TIMEOUT("REQUEST_TIMEOUT"),
    SERVER_FAULT("SERVER_FAULT"),
    STATUS_CODE_NOT_OK("STATUS_CODE_NOT_OK"),
    EMPTY_BODY("EMPTY_BODY"),
    INVALID_BODY("INVALID_BODY"),
    INVALID_JSON("INVALID_JSON"),
    WRONG_RESULT_FIELD("WRONG_RESULT_FIELD"),
    WRONG_RESULT_TIME_FIELD("WRONG_RESULT_TIME_FIELD");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Notificationv1CheckNotificationResponseErrorTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Notificationv1CheckNotificationResponseErrorTypeEnum fromValue(String value) {
        for (Notificationv1CheckNotificationResponseErrorTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
