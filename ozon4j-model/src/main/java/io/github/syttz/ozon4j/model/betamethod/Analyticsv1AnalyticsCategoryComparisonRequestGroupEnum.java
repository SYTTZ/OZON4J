package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 答案中的数据组分: - 按3级类目的{@code CATEGORY_3} ; - 按销售来源的{@code SOURCE} ; - 按卖家的{@code SELLER} ; - 按品牌的{@code BRAND} ; - 按出货集群的{@code CLUSTER} ; - 按价格的{@code PRICE_BOUNDARY}.
 */
public enum Analyticsv1AnalyticsCategoryComparisonRequestGroupEnum {

    CATEGORY_3("CATEGORY_3"),
    SOURCE("SOURCE"),
    SELLER("SELLER"),
    BRAND("BRAND"),
    CLUSTER("CLUSTER"),
    PRICE_BOUNDARY("PRICE_BOUNDARY");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Analyticsv1AnalyticsCategoryComparisonRequestGroupEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Analyticsv1AnalyticsCategoryComparisonRequestGroupEnum fromValue(String value) {
        for (Analyticsv1AnalyticsCategoryComparisonRequestGroupEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
