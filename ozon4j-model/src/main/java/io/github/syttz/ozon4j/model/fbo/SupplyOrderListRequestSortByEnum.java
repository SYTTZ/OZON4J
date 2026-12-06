package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 供应申请的参数是: - 根据申请创建日期的{@code ORDER_CREATION} ; - 根据申请状态更新的{@code ORDER_STATE_UPDATED_AT} ; - 根据 UTC的时段,{@code TIMESLOT_FROM_UTC} ; - 根据本地时间的时段,{@code TIMESLOT_FROM_LOCAL}.
 */
public enum SupplyOrderListRequestSortByEnum {

    ORDER_CREATION("ORDER_CREATION"),
    ORDER_STATE_UPDATED_AT("ORDER_STATE_UPDATED_AT"),
    TIMESLOT_FROM_UTC("TIMESLOT_FROM_UTC"),
    TIMESLOT_FROM_LOCAL("TIMESLOT_FROM_LOCAL");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    SupplyOrderListRequestSortByEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static SupplyOrderListRequestSortByEnum fromValue(String value) {
        for (SupplyOrderListRequestSortByEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
