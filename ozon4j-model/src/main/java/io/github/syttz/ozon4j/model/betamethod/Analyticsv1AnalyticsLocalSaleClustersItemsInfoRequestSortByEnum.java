package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 根据这些产品的分类参数: - {@code IMPACT_SHARE} 对过付的影响比例; - {@code LOCALITY} 本地销售的比例; - {@code OVERPAYMENT_TOTAL} 物流总过付; - {@code OVERPAYMENT_NON_LOCAL} 非本地销售的价格; - {@code OVERPAYMENT_DELTA} 与本地销售的价格差异.
 */
public enum Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestSortByEnum {

    IMPACT_SHARE("IMPACT_SHARE"),
    LOCALITY("LOCALITY"),
    OVERPAYMENT_TOTAL("OVERPAYMENT_TOTAL"),
    OVERPAYMENT_NON_LOCAL("OVERPAYMENT_NON_LOCAL"),
    OVERPAYMENT_DELTA("OVERPAYMENT_DELTA");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestSortByEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestSortByEnum fromValue(String value) {
        for (Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestSortByEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
