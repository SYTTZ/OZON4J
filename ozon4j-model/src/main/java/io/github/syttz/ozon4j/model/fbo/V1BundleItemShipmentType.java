package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 包装类型: - {@code BUNDLE_ITEM_SHIPMENT_TYPE_GENERAL} 普通商品; - {@code BUNDLE_ITEM_SHIPMENT_TYPE_BOX} 盒; - {@code BUNDLE_ITEM_SHIPMENT_TYPE_PALLET} 托盘.
 */
public enum V1BundleItemShipmentType {

    BUNDLE_ITEM_SHIPMENT_TYPE_GENERAL("BUNDLE_ITEM_SHIPMENT_TYPE_GENERAL"),
    BUNDLE_ITEM_SHIPMENT_TYPE_BOX("BUNDLE_ITEM_SHIPMENT_TYPE_BOX"),
    BUNDLE_ITEM_SHIPMENT_TYPE_PALLET("BUNDLE_ITEM_SHIPMENT_TYPE_PALLET");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1BundleItemShipmentType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1BundleItemShipmentType fromValue(String value) {
        for (V1BundleItemShipmentType candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
