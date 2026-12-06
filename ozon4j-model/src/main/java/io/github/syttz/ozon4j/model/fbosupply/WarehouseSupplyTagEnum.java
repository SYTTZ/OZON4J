package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum WarehouseSupplyTagEnum {

    UNSPECIFIED("UNSPECIFIED"),
    TRACEABLE("TRACEABLE"),
    ETTN_REQUIRED("ETTN_REQUIRED"),
    EVSD_REQUIRED("EVSD_REQUIRED"),
    MARKING_REQUIRED("MARKING_REQUIRED"),
    MARKING_POSSIBLE("MARKING_POSSIBLE"),
    JEWELRY("JEWELRY"),
    FREEZE_STOCK_FOR_MARKING_AFTER_ACCEPTANCE("FREEZE_STOCK_FOR_MARKING_AFTER_ACCEPTANCE"),
    UTD_REQUIRED("UTD_REQUIRED"),
    UNDEFINED("UNDEFINED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    WarehouseSupplyTagEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static WarehouseSupplyTagEnum fromValue(String value) {
        for (WarehouseSupplyTagEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
