package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 第一英里型号是{@code DropOff}或{@code Pickup}.
 */
public enum WarehouseFirstMileTypeFirstmiletype {

    DropOff("DropOff"),
    Pickup("Pickup");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    WarehouseFirstMileTypeFirstmiletype(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static WarehouseFirstMileTypeFirstmiletype fromValue(String value) {
        for (WarehouseFirstMileTypeFirstmiletype candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
