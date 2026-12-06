package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 错误级别的描述: - {@code ERROR_LEVEL_UNSPECIFIED} 未确定; - {@code ERROR_LEVEL_ERROR}  关键错误,商品不能出售; - {@code ERROR_LEVEL_INTERNAL}  关键错误,商品不能出售. - {@code ERROR_LEVEL_WARNING}  非关键错误,商品可以出售.
 */
public enum ErrorErrorLevel {

    ERROR_LEVEL_UNSPECIFIED("ERROR_LEVEL_UNSPECIFIED"),
    ERROR_LEVEL_ERROR("ERROR_LEVEL_ERROR"),
    ERROR_LEVEL_WARNING("ERROR_LEVEL_WARNING"),
    ERROR_LEVEL_INTERNAL("ERROR_LEVEL_INTERNAL");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ErrorErrorLevel(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ErrorErrorLevel fromValue(String value) {
        for (ErrorErrorLevel candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
