package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 选表: - {@code GMV} 货币表达销售量; - {@code GMV_GROWTH} 销售量比前期的百分比; - {@code ITEMS} 销售的商品数量; - {@code AIV} 销售的商品的平均价值; - {@code AIV_GROWTH} 百分比的商品价值的平均增长; - {@code SELLERS} 类目或细分点中的独家卖家数量; - {@code BRANDS} 类目或细分类中的独特品牌数量; - {@code CLUSTERS} 类型,地区或城市的销售特征相似; - {@code CATEGORY_SHARE} 类目的销售总量份额; - {@code LEADER_SHARE} 销售领导者的份额; - {@code BUYOUT} 购买商品的百分比.
 */
public enum Analyticsv1AnalyticsCategoryComparisonRequestMetricEnum {

    GMV("GMV"),
    GMV_GROWTH("GMV_GROWTH"),
    ITEMS("ITEMS"),
    AIV("AIV"),
    AIV_GROWTH("AIV_GROWTH"),
    SELLERS("SELLERS"),
    BRANDS("BRANDS"),
    CLUSTERS("CLUSTERS"),
    CATEGORY_SHARE("CATEGORY_SHARE"),
    LEADER_SHARE("LEADER_SHARE"),
    BUYOUT("BUYOUT");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Analyticsv1AnalyticsCategoryComparisonRequestMetricEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Analyticsv1AnalyticsCategoryComparisonRequestMetricEnum fromValue(String value) {
        for (Analyticsv1AnalyticsCategoryComparisonRequestMetricEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
