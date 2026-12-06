package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 种类的仓库,订单交付点或分类中心: - {@code WAREHOUSE_TYPE_DELIVERY_POINT} 订单交付点, - {@code WAREHOUSE_TYPE_ORDERS_RECEIVING_POINT} 订单接收点, - {@code WAREHOUSE_TYPE_SORTING_CENTER} 分类中心, - {@code WAREHOUSE_TYPE_FULL_FILLMENT}         跨道.
 */
public enum DraftGetWarehouseFboListResponseWarehouseType {

    WAREHOUSE_TYPE_DELIVERY_POINT("WAREHOUSE_TYPE_DELIVERY_POINT"),
    WAREHOUSE_TYPE_ORDERS_RECEIVING_POINT("WAREHOUSE_TYPE_ORDERS_RECEIVING_POINT"),
    WAREHOUSE_TYPE_SORTING_CENTER("WAREHOUSE_TYPE_SORTING_CENTER"),
    WAREHOUSE_TYPE_FULL_FILLMENT("WAREHOUSE_TYPE_FULL_FILLMENT"),
    WAREHOUSE_TYPE_CROSS_DOCK("WAREHOUSE_TYPE_CROSS_DOCK");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    DraftGetWarehouseFboListResponseWarehouseType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DraftGetWarehouseFboListResponseWarehouseType fromValue(String value) {
        for (DraftGetWarehouseFboListResponseWarehouseType candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
