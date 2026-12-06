package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum CancellationAllowabilityCanNotCancelSupplyReasonEnum {

    UNSPECIFIED("UNSPECIFIED"),
    INVALID_SUPPLY_STATE("INVALID_SUPPLY_STATE"),
    SUPPLY_IS_VIRTUAL("SUPPLY_IS_VIRTUAL"),
    SUPPLY_HAS_ACTIVE_UTD("SUPPLY_HAS_ACTIVE_UTD"),
    SUPPLY_DOES_NOT_BELONG_TO_COMPANY("SUPPLY_DOES_NOT_BELONG_TO_COMPANY"),
    PICKUP_SUPPLY_IS_LOCKED_DOWN("PICKUP_SUPPLY_IS_LOCKED_DOWN"),
    UNDEFINED("UNDEFINED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    CancellationAllowabilityCanNotCancelSupplyReasonEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static CancellationAllowabilityCanNotCancelSupplyReasonEnum fromValue(String value) {
        for (CancellationAllowabilityCanNotCancelSupplyReasonEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
