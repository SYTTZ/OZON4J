package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 发货地点类型: - {@code DELIVERY_POINT} 订单发送地点; - {@code SORTING_CENTER} 分类中心; - {@code CROSS_DOCK} 跨道克; - {@code ORDERS_RECEIVING_POINT} 接收地点; - {@code FULL_FILLMENT}  富菲尔门.
 */
public enum V1DraftMultiClusterCreateRequestDeliveryInfoDropOffWarehouseWarehouseTypeEnum {

    DELIVERY_POINT("DELIVERY_POINT"),
    SORTING_CENTER("SORTING_CENTER"),
    CROSS_DOCK("CROSS_DOCK"),
    ORDERS_RECEIVING_POINT("ORDERS_RECEIVING_POINT"),
    FULL_FILLMENT("FULL_FILLMENT");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1DraftMultiClusterCreateRequestDeliveryInfoDropOffWarehouseWarehouseTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1DraftMultiClusterCreateRequestDeliveryInfoDropOffWarehouseWarehouseTypeEnum fromValue(String value) {
        for (V1DraftMultiClusterCreateRequestDeliveryInfoDropOffWarehouseWarehouseTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
