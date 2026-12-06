package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 错误类型: - {@code UNSPECIFIED} 未确定; - {@code LESS_THAN_MIN} 小于最小值; - {@code GREATER_THAN_MAX} 大于最大值.
 */
public enum ValidationResultValidationErrorTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    LESS_THAN_MIN("LESS_THAN_MIN"),
    GREATER_THAN_MAX("GREATER_THAN_MAX");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ValidationResultValidationErrorTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ValidationResultValidationErrorTypeEnum fromValue(String value) {
        for (ValidationResultValidationErrorTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
