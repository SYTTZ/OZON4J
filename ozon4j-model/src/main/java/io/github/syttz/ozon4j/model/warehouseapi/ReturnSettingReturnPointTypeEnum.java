package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 返回点类型: - {@code UNSPECIFIED} 未确定; - {@code PVZ} 订单发送点; - {@code PPZ} 订单接收点.
 */
public enum ReturnSettingReturnPointTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    PVZ("PVZ"),
    PPZ("PPZ");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ReturnSettingReturnPointTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ReturnSettingReturnPointTypeEnum fromValue(String value) {
        for (ReturnSettingReturnPointTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
