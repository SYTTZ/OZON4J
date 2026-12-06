package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 仓库不可用原因: - {@code UNSPECIFIED} 未确定; - {@code NO_REASON} 没有原因; - {@code PARTIAL_MATRIX_AVAILABLE} 仓库不能接受部分商品; - {@code NOT_AVAILABLE_MATRIX} 仓库不能接受所有商品; - {@code NOT_AVAILABLE_RANK} 仓库由于排名无法获得; - {@code NOT_AVAILABLE_ROUTE} 没有可用路线; - {@code NOT_AVAILABLE_TIMESLOT_FOR_DROP_OFF_POINT} 没有出货地点的时机; - {@code NOT_AVAILABLE_TIMESLOT_FOR_STORAGE_WAREHOUSE} 没有时间机在交货仓库; - 发货和交货仓库没有时机; - {@code NOT_AVAILABLE_TIMESLOT_NO_REASON} 没有时机.
 */
public enum AvailabilityStatusInvalidReasonEnum {

    UNSPECIFIED("UNSPECIFIED"),
    NO_REASON("NO_REASON"),
    PARTIAL_MATRIX_AVAILABLE("PARTIAL_MATRIX_AVAILABLE"),
    NOT_AVAILABLE_MATRIX("NOT_AVAILABLE_MATRIX"),
    NOT_AVAILABLE_RANK("NOT_AVAILABLE_RANK"),
    NOT_AVAILABLE_ROUTE("NOT_AVAILABLE_ROUTE"),
    NOT_AVAILABLE_TIMESLOT_FOR_DROP_OFF_POINT("NOT_AVAILABLE_TIMESLOT_FOR_DROP_OFF_POINT"),
    NOT_AVAILABLE_TIMESLOT_FOR_STORAGE_WAREHOUSE("NOT_AVAILABLE_TIMESLOT_FOR_STORAGE_WAREHOUSE"),
    NOT_AVAILABLE_TIMESLOT_FOR_BOTH_WAREHOUSES("NOT_AVAILABLE_TIMESLOT_FOR_BOTH_WAREHOUSES"),
    NOT_AVAILABLE_TIMESLOT_NO_REASON("NOT_AVAILABLE_TIMESLOT_NO_REASON");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    AvailabilityStatusInvalidReasonEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static AvailabilityStatusInvalidReasonEnum fromValue(String value) {
        for (AvailabilityStatusInvalidReasonEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
