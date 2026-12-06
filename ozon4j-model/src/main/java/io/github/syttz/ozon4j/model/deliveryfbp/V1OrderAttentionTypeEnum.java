package io.github.syttz.ozon4j.model.deliveryfbp;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum V1OrderAttentionTypeEnum {

    ORDER_ATTENTION_TYPE_UNSPECIFIED("ORDER_ATTENTION_TYPE_UNSPECIFIED"),
    OLD("OLD"),
    TIME_SLOT_EXPIRED("TIME_SLOT_EXPIRED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1OrderAttentionTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1OrderAttentionTypeEnum fromValue(String value) {
        for (V1OrderAttentionTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
