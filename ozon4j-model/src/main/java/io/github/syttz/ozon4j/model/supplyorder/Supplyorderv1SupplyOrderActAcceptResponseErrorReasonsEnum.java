package io.github.syttz.ozon4j.model.supplyorder;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Supplyorderv1SupplyOrderActAcceptResponseErrorReasonsEnum {

    UNSPECIFIED("UNSPECIFIED"),
    INVALID_STATE("INVALID_STATE"),
    SUPPLY_WITH_UTD("SUPPLY_WITH_UTD");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Supplyorderv1SupplyOrderActAcceptResponseErrorReasonsEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Supplyorderv1SupplyOrderActAcceptResponseErrorReasonsEnum fromValue(String value) {
        for (Supplyorderv1SupplyOrderActAcceptResponseErrorReasonsEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
