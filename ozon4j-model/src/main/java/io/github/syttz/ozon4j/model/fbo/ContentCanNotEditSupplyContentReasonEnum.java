package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ContentCanNotEditSupplyContentReasonEnum {

    UNSPECIFIED("UNSPECIFIED"),
    INCORRECT_SUPPLY_STATE("INCORRECT_SUPPLY_STATE"),
    DEADLINE("DEADLINE"),
    UTD_IS_UPLOADED("UTD_IS_UPLOADED"),
    STORAGE_WAREHOUSE_IS_NOT_WMS("STORAGE_WAREHOUSE_IS_NOT_WMS"),
    CONTRACT_IS_NOT_VALID_FOR_HANDLING_ORDERS("CONTRACT_IS_NOT_VALID_FOR_HANDLING_ORDERS"),
    SUPPLY_IS_VIRTUAL("SUPPLY_IS_VIRTUAL"),
    SUPPLY_DOES_NOT_BELONG_TO_COMPANY("SUPPLY_DOES_NOT_BELONG_TO_COMPANY"),
    UNDEFINED("UNDEFINED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ContentCanNotEditSupplyContentReasonEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ContentCanNotEditSupplyContentReasonEnum fromValue(String value) {
        for (ContentCanNotEditSupplyContentReasonEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
