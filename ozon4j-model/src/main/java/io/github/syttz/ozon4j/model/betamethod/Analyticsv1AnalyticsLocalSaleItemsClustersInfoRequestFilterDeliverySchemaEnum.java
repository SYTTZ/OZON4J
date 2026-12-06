package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 销售方案: - {@code ALL} 所有方案; - {@code FBO}; - {@code FBS}.
 */
public enum Analyticsv1AnalyticsLocalSaleItemsClustersInfoRequestFilterDeliverySchemaEnum {

    ALL("ALL"),
    FBO("FBO"),
    FBS("FBS");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Analyticsv1AnalyticsLocalSaleItemsClustersInfoRequestFilterDeliverySchemaEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Analyticsv1AnalyticsLocalSaleItemsClustersInfoRequestFilterDeliverySchemaEnum fromValue(String value) {
        for (Analyticsv1AnalyticsLocalSaleItemsClustersInfoRequestFilterDeliverySchemaEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
