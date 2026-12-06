package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Supplyorderv2SupplyOrderTimeslotListResponseTimeslotChangeForbiddenErrorReasonsEnum {

    INVALID_ORDER_STATE("INVALID_ORDER_STATE"),
    IS_VIRTUAL("IS_VIRTUAL"),
    SET_TIMESLOT_DEADLINE_EXCEED("SET_TIMESLOT_DEADLINE_EXCEED"),
    ORDER_DOES_NOT_BELONG_TO_COMPANY("ORDER_DOES_NOT_BELONG_TO_COMPANY");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Supplyorderv2SupplyOrderTimeslotListResponseTimeslotChangeForbiddenErrorReasonsEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Supplyorderv2SupplyOrderTimeslotListResponseTimeslotChangeForbiddenErrorReasonsEnum fromValue(String value) {
        for (Supplyorderv2SupplyOrderTimeslotListResponseTimeslotChangeForbiddenErrorReasonsEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
