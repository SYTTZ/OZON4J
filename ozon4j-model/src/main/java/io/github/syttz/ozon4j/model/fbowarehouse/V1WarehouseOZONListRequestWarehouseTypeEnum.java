package io.github.syttz.ozon4j.model.fbowarehouse;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum V1WarehouseOZONListRequestWarehouseTypeEnum {

    FULL_FILLMENT("FULL_FILLMENT"),
    FULL_FILLMENT_RETURNS("FULL_FILLMENT_RETURNS"),
    FULL_FILLMENT_DEFECT("FULL_FILLMENT_DEFECT"),
    EXPRESS_DARK_STORE("EXPRESS_DARK_STORE"),
    CROSS_DOCK("CROSS_DOCK"),
    SORTING_CENTER("SORTING_CENTER"),
    PHARMACY("PHARMACY"),
    DISTRIBUTION_CENTER("DISTRIBUTION_CENTER"),
    ORDERS_RECEIVING_POINT("ORDERS_RECEIVING_POINT"),
    OUTSOURCE_FF("OUTSOURCE_FF"),
    B2B("B2B"),
    EXTERNAL_FF("EXTERNAL_FF");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1WarehouseOZONListRequestWarehouseTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1WarehouseOZONListRequestWarehouseTypeEnum fromValue(String value) {
        for (V1WarehouseOZONListRequestWarehouseTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
