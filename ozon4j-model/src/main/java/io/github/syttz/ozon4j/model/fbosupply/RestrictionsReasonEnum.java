package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum RestrictionsReasonEnum {

    UNKNOWN("UNKNOWN"),
    SKU_HAS_NO_SALES("SKU_HAS_NO_SALES"),
    SKU_HAS_QUANTITY_LIMIT("SKU_HAS_QUANTITY_LIMIT");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    RestrictionsReasonEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static RestrictionsReasonEnum fromValue(String value) {
        for (RestrictionsReasonEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
