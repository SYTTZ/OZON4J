package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 检查状态: - {@code UNSPECIFIED} 未确定; - {@code NOT_VALID} 商品未经过检查.
 */
public enum ValidationResultItemStateEnum {

    UNSPECIFIED("UNSPECIFIED"),
    NOT_VALID("NOT_VALID");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ValidationResultItemStateEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ValidationResultItemStateEnum fromValue(String value) {
        for (ValidationResultItemStateEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
