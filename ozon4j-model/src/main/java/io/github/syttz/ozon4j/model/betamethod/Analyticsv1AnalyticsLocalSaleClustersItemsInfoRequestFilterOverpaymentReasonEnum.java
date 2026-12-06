package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestFilterOverpaymentReasonEnum {

    NO_SUPPLIES_TO_CLUSTER("NO_SUPPLIES_TO_CLUSTER"),
    MISSING_ITEMS_IN_CLUSTER("MISSING_ITEMS_IN_CLUSTER"),
    FREQUENT_OUT_OF_STOCK("FREQUENT_OUT_OF_STOCK");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestFilterOverpaymentReasonEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestFilterOverpaymentReasonEnum fromValue(String value) {
        for (Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestFilterOverpaymentReasonEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
