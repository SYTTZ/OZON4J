package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 标签类型: - {@code UNSPECIFIED} 未知类型; - {@code BIG} 大标签; - {@code SMALL} 小标签.
 */
public enum WarehouseCarriageLabelTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    BIG("BIG"),
    SMALL("SMALL");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    WarehouseCarriageLabelTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static WarehouseCarriageLabelTypeEnum fromValue(String value) {
        for (WarehouseCarriageLabelTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
