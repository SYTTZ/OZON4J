package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 包装类型: - {@code SHIPMENT_TYPE_UNSPECIFIED} 未显示; - {@code SHIPMENT_TYPE_GENERAL} 普通商品; - {@code SHIPMENT_TYPE_BOX} 盒; - {@code SHIPMENT_TYPE_PALLET} 包装.
 */
public enum SourceShipmentType {

    SHIPMENT_TYPE_UNSPECIFIED("SHIPMENT_TYPE_UNSPECIFIED"),
    SHIPMENT_TYPE_GENERAL("SHIPMENT_TYPE_GENERAL"),
    SHIPMENT_TYPE_BOX("SHIPMENT_TYPE_BOX"),
    SHIPMENT_TYPE_PALLET("SHIPMENT_TYPE_PALLET");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    SourceShipmentType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static SourceShipmentType fromValue(String value) {
        for (SourceShipmentType candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
