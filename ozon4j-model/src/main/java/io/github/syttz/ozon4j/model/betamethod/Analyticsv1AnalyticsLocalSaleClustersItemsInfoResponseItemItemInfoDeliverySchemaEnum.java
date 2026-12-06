package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponseItemItemInfoDeliverySchemaEnum {

    FBO("FBO"),
    FBS("FBS");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponseItemItemInfoDeliverySchemaEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponseItemItemInfoDeliverySchemaEnum fromValue(String value) {
        for (Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponseItemItemInfoDeliverySchemaEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
