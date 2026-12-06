package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 由于未经确定,由于未经确定,货物未被运送到所指定的时段,由于未经指定时段,由于未经指定时段,由于未经指定时段,货物未被运送到所指定的时段,由于未经指定时段,由于未经指定时段,货物未被运送到 {@code ReadyToSupply}状态,由于未经指定时段,货物未被运送到所指定的时段,由于未经指定时段,货物未被运送到所指定的时段,由于未经确定时段,货物未经确认时段,由于未经确定时段,货物未经确认时段,由于未经确定时段,货物未经查到中.
 */
public enum SupplyOverdueReasonEnum {

    UNSPECIFIED("UNSPECIFIED"),
    ORDER_TIMESLOT_EXPIRED("ORDER_TIMESLOT_EXPIRED"),
    ORDER_TIMESLOT_NOT_SELECTED("ORDER_TIMESLOT_NOT_SELECTED"),
    NOT_READY_FOR_PICKUP("NOT_READY_FOR_PICKUP"),
    PICKUP_FAILED("PICKUP_FAILED"),
    UNDEFINED("UNDEFINED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    SupplyOverdueReasonEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static SupplyOverdueReasonEnum fromValue(String value) {
        for (SupplyOverdueReasonEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
