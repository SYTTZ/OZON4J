package io.github.syttz.ozon4j.model.rfbs;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 时间要组装.
 */
public enum V1WarehouseERFBSNonIntegratedCreateRequestDeliveryMethodCutin {

    N15(15L),
    N30(30L),
    N60(60L),
    N120(120L),
    N180(180L),
    N240(240L),
    N300(300L),
    N360(360L),
    N420(420L),
    N480(480L);

    @JsonValue
    private final Long value;

    V1WarehouseERFBSNonIntegratedCreateRequestDeliveryMethodCutin(Long value) {
        this.value = value;
    }

    public Long getValue() {
        return value;
    }

    @JsonCreator
    public static V1WarehouseERFBSNonIntegratedCreateRequestDeliveryMethodCutin fromValue(Long value) {
        for (V1WarehouseERFBSNonIntegratedCreateRequestDeliveryMethodCutin candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
