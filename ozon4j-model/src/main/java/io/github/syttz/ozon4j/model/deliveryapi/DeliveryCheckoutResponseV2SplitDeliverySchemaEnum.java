package io.github.syttz.ozon4j.model.deliveryapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 交付方案: - {@code UNSPECIFIED} 未确定; - {@code FBO}  FBO; - {@code FBS}  FBS.
 */
public enum DeliveryCheckoutResponseV2SplitDeliverySchemaEnum {

    UNSPECIFIED("UNSPECIFIED"),
    FBO("FBO"),
    FBS("FBS");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    DeliveryCheckoutResponseV2SplitDeliverySchemaEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DeliveryCheckoutResponseV2SplitDeliverySchemaEnum fromValue(String value) {
        for (DeliveryCheckoutResponseV2SplitDeliverySchemaEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
