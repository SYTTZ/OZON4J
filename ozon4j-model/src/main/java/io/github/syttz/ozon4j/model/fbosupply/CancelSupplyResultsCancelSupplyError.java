package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum CancelSupplyResultsCancelSupplyError {

    INVALID_SUPPLY_STATE("INVALID_SUPPLY_STATE"),
    SUPPLY_DOES_NOT_BELONG_TO_CONTRACTOR("SUPPLY_DOES_NOT_BELONG_TO_CONTRACTOR"),
    SUPPLY_DOES_NOT_BELONG_TO_COMPANY("SUPPLY_DOES_NOT_BELONG_TO_COMPANY"),
    SUPPLY_DOES_NOT_BELONG_TO_ORDER("SUPPLY_DOES_NOT_BELONG_TO_ORDER"),
    SUPPLY_BELONGS_TO_VIRTUAL_ORDER("SUPPLY_BELONGS_TO_VIRTUAL_ORDER"),
    OTHER_ASYNCHRONOUS_OPERATION_IN_PROGRESS("OTHER_ASYNCHRONOUS_OPERATION_IN_PROGRESS");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    CancelSupplyResultsCancelSupplyError(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static CancelSupplyResultsCancelSupplyError fromValue(String value) {
        for (CancelSupplyResultsCancelSupplyError candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
