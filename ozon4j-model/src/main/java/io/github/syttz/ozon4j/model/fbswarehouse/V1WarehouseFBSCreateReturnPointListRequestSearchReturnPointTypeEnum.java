package io.github.syttz.ozon4j.model.fbswarehouse;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum V1WarehouseFBSCreateReturnPointListRequestSearchReturnPointTypeEnum {

    PVZ("PVZ"),
    PPZ("PPZ"),
    SC("SC");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1WarehouseFBSCreateReturnPointListRequestSearchReturnPointTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1WarehouseFBSCreateReturnPointListRequestSearchReturnPointTypeEnum fromValue(String value) {
        for (V1WarehouseFBSCreateReturnPointListRequestSearchReturnPointTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
