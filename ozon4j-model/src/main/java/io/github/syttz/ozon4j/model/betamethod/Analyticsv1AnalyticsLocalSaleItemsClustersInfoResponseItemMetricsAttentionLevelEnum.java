package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 影响过度付费水平: - {@code LOW} 低; - {@code MEDIUM} 中等; - {@code HIGH} 高.
 */
public enum Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponseItemMetricsAttentionLevelEnum {

    LOW("LOW"),
    MEDIUM("MEDIUM"),
    HIGH("HIGH");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponseItemMetricsAttentionLevelEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponseItemMetricsAttentionLevelEnum fromValue(String value) {
        for (Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponseItemMetricsAttentionLevelEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
