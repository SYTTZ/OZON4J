package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Analyticsv1AnalyticsDecommissionedGoodsRequestFilterCompensationEnum {

    NO_COMPENSATION("NO_COMPENSATION"),
    PRELIMINARY_COMPENSATION("PRELIMINARY_COMPENSATION"),
    CLOSED_COMPENSATION("CLOSED_COMPENSATION");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Analyticsv1AnalyticsDecommissionedGoodsRequestFilterCompensationEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Analyticsv1AnalyticsDecommissionedGoodsRequestFilterCompensationEnum fromValue(String value) {
        for (Analyticsv1AnalyticsDecommissionedGoodsRequestFilterCompensationEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
