package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TimeslotCanNotSetTimeslotReasonEnum {

    UNSPECIFIED("UNSPECIFIED"),
    INVALID_ORDER_STATE("INVALID_ORDER_STATE"),
    ORDER_IS_VIRTUAL("ORDER_IS_VIRTUAL"),
    SET_TIMESLOT_DEADLINE_EXCEED("SET_TIMESLOT_DEADLINE_EXCEED"),
    ORDER_DOES_NOT_BELONG_TO_COMPANY("ORDER_DOES_NOT_BELONG_TO_COMPANY"),
    UNDEFINED("UNDEFINED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    TimeslotCanNotSetTimeslotReasonEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static TimeslotCanNotSetTimeslotReasonEnum fromValue(String value) {
        for (TimeslotCanNotSetTimeslotReasonEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
