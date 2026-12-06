package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 过度支付的原因: - {@code NO_SUPPLIES_TO_CLUSTER} 没有交付到集群中; - {@code MISSING_ITEMS_IN_CLUSTER} 所有商品都没有交付到集群中; - {@code FREQUENT_OUT_OF_STOCK} 经常货物会结束.
 */
public enum Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponseItemMetricsOverpaymentReasonInfoOverpaymentReasonEnum {

    NO_SUPPLIES_TO_CLUSTER("NO_SUPPLIES_TO_CLUSTER"),
    MISSING_ITEMS_IN_CLUSTER("MISSING_ITEMS_IN_CLUSTER"),
    FREQUENT_OUT_OF_STOCK("FREQUENT_OUT_OF_STOCK");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponseItemMetricsOverpaymentReasonInfoOverpaymentReasonEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponseItemMetricsOverpaymentReasonInfoOverpaymentReasonEnum fromValue(String value) {
        for (Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponseItemMetricsOverpaymentReasonInfoOverpaymentReasonEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
