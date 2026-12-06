package io.github.syttz.ozon4j.model.draftdirect;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 错误状态: - {@code STATUS_UNSPECIFIED} 未确定; - {@code CONFIRMATION} 预计申请取消的确认; - {@code CANCELED} 确认得到; - {@code NOT_CANCELED} 确认未得到.
 */
public enum V1CancellationStateStatus {

    STATUS_UNSPECIFIED("STATUS_UNSPECIFIED"),
    CONFIRMATION("CONFIRMATION"),
    CANCELED("CANCELED"),
    NOT_CANCELED("NOT_CANCELED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1CancellationStateStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1CancellationStateStatus fromValue(String value) {
        for (V1CancellationStateStatus candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
