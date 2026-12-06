package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 交付类型: - {@code DROPOFF} 送送到接收点; - {@code PICKUP} 送送送给快递员.
 */
public enum V1DraftCrossdockCreateRequestDeliveryInfoTypeEnum {

    DROPOFF("DROPOFF"),
    PICKUP("PICKUP");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1DraftCrossdockCreateRequestDeliveryInfoTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1DraftCrossdockCreateRequestDeliveryInfoTypeEnum fromValue(String value) {
        for (V1DraftCrossdockCreateRequestDeliveryInfoTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
