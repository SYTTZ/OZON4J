package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 交付频率: - {@code ONE_WEEK} 每周一次; - {@code TWO_WEEKS} 每两周一次; - {@code FOUR_WEEKS} 每四周一次; - {@code EIGHT_WEEKS} 每八周一次.
 */
public enum Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestFilterSupplyPeriodEnum {

    ONE_WEEK("ONE_WEEK"),
    TWO_WEEKS("TWO_WEEKS"),
    FOUR_WEEKS("FOUR_WEEKS"),
    EIGHT_WEEKS("EIGHT_WEEKS");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestFilterSupplyPeriodEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestFilterSupplyPeriodEnum fromValue(String value) {
        for (Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestFilterSupplyPeriodEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
