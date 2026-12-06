package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 时间: - {@code WEEK} 一个星期, - {@code MONTH} 一个月, - {@code QUARTER} 一个季度, - {@code YEAR} 一年.
 */
public enum Analyticsv1AnalyticsCategoryComparisonRequestPeriodEnum {

    WEEK("WEEK"),
    MONTH("MONTH"),
    QUARTER("QUARTER"),
    YEAR("YEAR");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Analyticsv1AnalyticsCategoryComparisonRequestPeriodEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Analyticsv1AnalyticsCategoryComparisonRequestPeriodEnum fromValue(String value) {
        for (Analyticsv1AnalyticsCategoryComparisonRequestPeriodEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
