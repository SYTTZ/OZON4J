package io.github.syttz.ozon4j.model.fbswarehouse;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum V1WarehouseFBSUpdateReturnPointListRequestSearchReturnPointTypeEnum {

    PVZ("PVZ"),
    PPZ("PPZ"),
    SC("SC");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1WarehouseFBSUpdateReturnPointListRequestSearchReturnPointTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1WarehouseFBSUpdateReturnPointListRequestSearchReturnPointTypeEnum fromValue(String value) {
        for (V1WarehouseFBSUpdateReturnPointListRequestSearchReturnPointTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
