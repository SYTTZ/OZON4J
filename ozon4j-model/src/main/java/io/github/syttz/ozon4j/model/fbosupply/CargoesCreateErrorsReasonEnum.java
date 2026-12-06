package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum CargoesCreateErrorsReasonEnum {

    ERROR_REASON_UNSPECIFIED("ERROR_REASON_UNSPECIFIED"),
    INVALID_STATE("INVALID_STATE"),
    VALIDATION_FAILED("VALIDATION_FAILED"),
    WAREHOUSE_LIMITS_EXCEED("WAREHOUSE_LIMITS_EXCEED"),
    SUPPLY_NOT_BELONG_CONTRACTOR("SUPPLY_NOT_BELONG_CONTRACTOR"),
    SUPPLY_NOT_BELONG_COMPANY("SUPPLY_NOT_BELONG_COMPANY"),
    IS_FINALIZED("IS_FINALIZED"),
    SKU_DISTRIBUTION_DISABLED("SKU_DISTRIBUTION_DISABLED"),
    SUPPLY_IS_NOT_EMPTY("SUPPLY_IS_NOT_EMPTY"),
    OPERATION_NOT_FOUND("OPERATION_NOT_FOUND"),
    OPERATION_FAILED("OPERATION_FAILED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    CargoesCreateErrorsReasonEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static CargoesCreateErrorsReasonEnum fromValue(String value) {
        for (CargoesCreateErrorsReasonEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
