package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 限制状态: - 没有使用{@code DISABLED}; - 适用于{@code ENABLED}.
 */
public enum Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponseRestrictionsMaxTotalQuantityToSupplyApplicabilityEnum {

    DISABLED("DISABLED"),
    ENABLED("ENABLED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponseRestrictionsMaxTotalQuantityToSupplyApplicabilityEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponseRestrictionsMaxTotalQuantityToSupplyApplicabilityEnum fromValue(String value) {
        for (Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponseRestrictionsMaxTotalQuantityToSupplyApplicabilityEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
