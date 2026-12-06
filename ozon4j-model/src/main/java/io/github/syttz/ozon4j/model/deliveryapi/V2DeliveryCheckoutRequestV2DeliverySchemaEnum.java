package io.github.syttz.ozon4j.model.deliveryapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 交付方案: - ZX100XZZ  Ozon 选择; - {@code FBO}  FBO; - {@code FBS}  FBS.
 */
public enum V2DeliveryCheckoutRequestV2DeliverySchemaEnum {

    MIX("MIX"),
    FBO("FBO"),
    FBS("FBS");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V2DeliveryCheckoutRequestV2DeliverySchemaEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V2DeliveryCheckoutRequestV2DeliverySchemaEnum fromValue(String value) {
        for (V2DeliveryCheckoutRequestV2DeliverySchemaEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
