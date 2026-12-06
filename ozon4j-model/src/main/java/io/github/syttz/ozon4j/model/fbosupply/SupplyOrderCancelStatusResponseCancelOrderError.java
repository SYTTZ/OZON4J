package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum SupplyOrderCancelStatusResponseCancelOrderError {

    INVALID_ORDER_STATE("INVALID_ORDER_STATE"),
    ORDER_IS_VIRTUAL("ORDER_IS_VIRTUAL"),
    ORDER_DOES_NOT_BELONG_TO_CONTRACTOR("ORDER_DOES_NOT_BELONG_TO_CONTRACTOR"),
    ORDER_DOES_NOT_BELONG_TO_COMPANY("ORDER_DOES_NOT_BELONG_TO_COMPANY"),
    OTHER_ASYNCHRONOUS_OPERATION_IN_PROGRESS("OTHER_ASYNCHRONOUS_OPERATION_IN_PROGRESS");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    SupplyOrderCancelStatusResponseCancelOrderError(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static SupplyOrderCancelStatusResponseCancelOrderError fromValue(String value) {
        for (SupplyOrderCancelStatusResponseCancelOrderError candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
