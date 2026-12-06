package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Analyticsv1AnalyticsDecommissionedGoodsRequestFilterDisposeReasonEnum {

    ECONOM_UTILIZATION("ECONOM_UTILIZATION"),
    SELLER_UTILIZATION("SELLER_UTILIZATION"),
    MISSED_DEADLINE("MISSED_DEADLINE"),
    MISSED_COURIER_DELIVERY("MISSED_COURIER_DELIVERY"),
    PROHIBITED_FOR_SALE("PROHIBITED_FOR_SALE"),
    EXPIRED("EXPIRED"),
    DAMAGED_DUE_TO_PACKAGING("DAMAGED_DUE_TO_PACKAGING"),
    DAMAGED_BY_CUSTOMER("DAMAGED_BY_CUSTOMER"),
    SPILLED_DUE_TO_PACKAGING("SPILLED_DUE_TO_PACKAGING"),
    OZON_DEFECT("OZON_DEFECT"),
    OZON_LOSS("OZON_LOSS"),
    OTHER("OTHER"),
    REZON("REZON"),
    AUTODISPOSAL_STOCK("AUTODISPOSAL_STOCK"),
    RETURNS_AUTO_INVALID("RETURNS_AUTO_INVALID"),
    RETURNS_AUTO_VALID("RETURNS_AUTO_VALID"),
    TRUSTBASED_ACCEPTANCE("TRUSTBASED_ACCEPTANCE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Analyticsv1AnalyticsDecommissionedGoodsRequestFilterDisposeReasonEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Analyticsv1AnalyticsDecommissionedGoodsRequestFilterDisposeReasonEnum fromValue(String value) {
        for (Analyticsv1AnalyticsDecommissionedGoodsRequestFilterDisposeReasonEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
