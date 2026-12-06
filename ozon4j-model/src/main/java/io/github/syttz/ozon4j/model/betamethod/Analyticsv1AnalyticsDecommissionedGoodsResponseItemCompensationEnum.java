package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 补偿类型: - 无补偿的{@code NO_COMPENSATION} ; - 预先的补偿的{@code PRELIMINARY_COMPENSATION} ;
 */
public enum Analyticsv1AnalyticsDecommissionedGoodsResponseItemCompensationEnum {

    NO_COMPENSATION("NO_COMPENSATION"),
    PRELIMINARY_COMPENSATION("PRELIMINARY_COMPENSATION"),
    CLOSED_COMPENSATION("CLOSED_COMPENSATION");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Analyticsv1AnalyticsDecommissionedGoodsResponseItemCompensationEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Analyticsv1AnalyticsDecommissionedGoodsResponseItemCompensationEnum fromValue(String value) {
        for (Analyticsv1AnalyticsDecommissionedGoodsResponseItemCompensationEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
