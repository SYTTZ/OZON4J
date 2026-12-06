package io.github.syttz.ozon4j.model.deliveryfbp;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 订单状态: - {@code ORDER_STATUS_UNSPECIFIED} 未确定; - {@code READY_TO_SUPPLY} 准备出货; - {@code FILLING_DELIVERY_DETAILS} 填写出货数据; - {@code COURIER_ASSIGNED} 快递员指定的; - {@code COURIER_PICKED_UP} 快递员接收出货; - {@code ACCEPTANCE_AT_DROP_OFF_POINT} 在下降点接受; - {@code IN_TRANSIT_TO_STORAGE_WAREHOUSE} 在放货仓库的途中; - {@code ACCEPTANCE_AT_STORAGE_WAREHOUSE} 在仓库接收; - {@code CANCELLED} 申请被取消.
 */
public enum V1OrderStatusEnum {

    ORDER_STATUS_UNSPECIFIED("ORDER_STATUS_UNSPECIFIED"),
    READY_TO_SUPPLY("READY_TO_SUPPLY"),
    FILLING_DELIVERY_DETAILS("FILLING_DELIVERY_DETAILS"),
    COURIER_ASSIGNED("COURIER_ASSIGNED"),
    COURIER_PICKED_UP("COURIER_PICKED_UP"),
    ACCEPTANCE_AT_DROP_OFF_POINT("ACCEPTANCE_AT_DROP_OFF_POINT"),
    IN_TRANSIT_TO_STORAGE_WAREHOUSE("IN_TRANSIT_TO_STORAGE_WAREHOUSE"),
    ACCEPTANCE_AT_STORAGE_WAREHOUSE("ACCEPTANCE_AT_STORAGE_WAREHOUSE"),
    CANCELLED("CANCELLED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1OrderStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1OrderStatusEnum fromValue(String value) {
        for (V1OrderStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
