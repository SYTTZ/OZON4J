package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum V1UpdateTimeslotError {

    UPDATE_TIMESLOT_ERROR_UNSPECIFIED("UPDATE_TIMESLOT_ERROR_UNSPECIFIED"),
    UPDATE_TIMESLOT_ERROR_INVALID_ORDER_STATE("UPDATE_TIMESLOT_ERROR_INVALID_ORDER_STATE"),
    UPDATE_TIMESLOT_ERROR_INCOMPATIBLE_ORDER_FLOW("UPDATE_TIMESLOT_ERROR_INCOMPATIBLE_ORDER_FLOW"),
    UPDATE_TIMESLOT_ERROR_SET_TIMESLOT_DEADLINE_EXCEED("UPDATE_TIMESLOT_ERROR_SET_TIMESLOT_DEADLINE_EXCEED"),
    UPDATE_TIMESLOT_ERROR_OUT_OF_ALLOWED_RANGE("UPDATE_TIMESLOT_ERROR_OUT_OF_ALLOWED_RANGE"),
    UPDATE_TIMESLOT_ERROR_ORDER_NOT_BELONG_CONTRACTOR("UPDATE_TIMESLOT_ERROR_ORDER_NOT_BELONG_CONTRACTOR"),
    UPDATE_TIMESLOT_ERROR_ORDER_NOT_BELONG_COMPANY("UPDATE_TIMESLOT_ERROR_ORDER_NOT_BELONG_COMPANY"),
    UPDATE_TIMESLOT_ERROR_PICKUP_ORDER_LIMIT_EXCEEDED("UPDATE_TIMESLOT_ERROR_PICKUP_ORDER_LIMIT_EXCEEDED"),
    UPDATE_TIMESLOT_ERROR_LIMIT_OF_CHANGING_TIMESLOT_EXCEEDED("UPDATE_TIMESLOT_ERROR_LIMIT_OF_CHANGING_TIMESLOT_EXCEEDED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1UpdateTimeslotError(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1UpdateTimeslotError fromValue(String value) {
        for (V1UpdateTimeslotError candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
