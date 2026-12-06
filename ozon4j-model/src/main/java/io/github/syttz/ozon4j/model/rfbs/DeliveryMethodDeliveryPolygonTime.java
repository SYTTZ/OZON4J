package io.github.syttz.ozon4j.model.rfbs;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 在这个场地,货物的分钟时间.
 */
public enum DeliveryMethodDeliveryPolygonTime {

    N15(15L),
    N30(30L),
    N45(45L),
    N60(60L),
    N90(90L),
    N120(120L),
    N150(150L);

    @JsonValue
    private final Long value;

    DeliveryMethodDeliveryPolygonTime(Long value) {
        this.value = value;
    }

    public Long getValue() {
        return value;
    }

    @JsonCreator
    public static DeliveryMethodDeliveryPolygonTime fromValue(Long value) {
        for (DeliveryMethodDeliveryPolygonTime candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
