package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum V3ServiceType {

    IS_CODE_SERVICE("IS_CODE_SERVICE"),
    IS_NO_CODE_SERVICE("IS_NO_CODE_SERVICE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V3ServiceType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V3ServiceType fromValue(String value) {
        for (V3ServiceType candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
