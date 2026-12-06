package io.github.syttz.ozon4j.model.fbswarehouse;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 返回点类型: - {@code UNSPECIFIED} 未确定; - {@code PVZ} 订单发送点; - {@code PPZ} 订单接收点; - {@code SC} 分类中心.
 */
public enum V1WarehouseFBSUpdateReturnPointListResponseReturnPointTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    PVZ("PVZ"),
    PPZ("PPZ"),
    SC("SC");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1WarehouseFBSUpdateReturnPointListResponseReturnPointTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1WarehouseFBSUpdateReturnPointListResponseReturnPointTypeEnum fromValue(String value) {
        for (V1WarehouseFBSUpdateReturnPointListResponseReturnPointTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
