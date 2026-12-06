package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 储藏,订单交付点或分类中心的类型: - {@code DELIVERY_POINT} 订单交付点; - {@code SORTING_CENTER} 分类中心; - {@code CROSS_DOCK} 跨道кинг; - {@code ORDERS_RECEIVING_POINT} 专业接收点; - {@code FULL_FILLMENT}  富尔菲尔门.
 */
public enum V1DraftCrossdockCreateRequestDeliveryInfoDropOffWarehouseWarehouseTypeEnum {

    DELIVERY_POINT("DELIVERY_POINT"),
    SORTING_CENTER("SORTING_CENTER"),
    CROSS_DOCK("CROSS_DOCK"),
    ORDERS_RECEIVING_POINT("ORDERS_RECEIVING_POINT"),
    FULL_FILLMENT("FULL_FILLMENT");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1DraftCrossdockCreateRequestDeliveryInfoDropOffWarehouseWarehouseTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1DraftCrossdockCreateRequestDeliveryInfoDropOffWarehouseWarehouseTypeEnum fromValue(String value) {
        for (V1DraftCrossdockCreateRequestDeliveryInfoDropOffWarehouseWarehouseTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
