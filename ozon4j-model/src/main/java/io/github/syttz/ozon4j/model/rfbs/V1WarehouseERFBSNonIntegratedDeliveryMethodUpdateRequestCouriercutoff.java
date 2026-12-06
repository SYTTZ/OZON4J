package io.github.syttz.ozon4j.model.rfbs;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 运输速度.
 */
public enum V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequestCouriercutoff {

    N5(5L),
    N10(10L),
    N15(15L),
    N20(20L),
    N25(25L),
    N30(30L),
    N35(35L),
    N40(40L),
    N45(45L);

    @JsonValue
    private final Long value;

    V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequestCouriercutoff(Long value) {
        this.value = value;
    }

    public Long getValue() {
        return value;
    }

    @JsonCreator
    public static V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequestCouriercutoff fromValue(Long value) {
        for (V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequestCouriercutoff candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
