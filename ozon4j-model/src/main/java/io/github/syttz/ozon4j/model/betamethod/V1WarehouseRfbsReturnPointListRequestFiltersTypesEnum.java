package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum V1WarehouseRfbsReturnPointListRequestFiltersTypesEnum {

    PVZ("PVZ"),
    PPZ("PPZ");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1WarehouseRfbsReturnPointListRequestFiltersTypesEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1WarehouseRfbsReturnPointListRequestFiltersTypesEnum fromValue(String value) {
        for (V1WarehouseRfbsReturnPointListRequestFiltersTypesEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
