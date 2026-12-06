package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 交付方案: - {@code FBO} 从Ozon仓库到达; - {@code FBS} 从自己的仓库到达.
 */
public enum Analyticsv1AnalyticsDecommissionedGoodsRequestFilterDeliverySchemaEnum {

    FBO("FBO"),
    FBS("FBS");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Analyticsv1AnalyticsDecommissionedGoodsRequestFilterDeliverySchemaEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Analyticsv1AnalyticsDecommissionedGoodsRequestFilterDeliverySchemaEnum fromValue(String value) {
        for (Analyticsv1AnalyticsDecommissionedGoodsRequestFilterDeliverySchemaEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
