package io.github.syttz.ozon4j.model.deliveryapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 送货方式: - {@code UNSPECIFIED} 未确定; - {@code POSTAMAT} 在邮件中; - {@code COURIER} 通过快递; - {@code PVZ} 到自出口点.
 */
public enum DeliveryMethodDeliveryTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    POSTAMAT("POSTAMAT"),
    COURIER("COURIER"),
    PVZ("PVZ");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    DeliveryMethodDeliveryTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DeliveryMethodDeliveryTypeEnum fromValue(String value) {
        for (DeliveryMethodDeliveryTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
