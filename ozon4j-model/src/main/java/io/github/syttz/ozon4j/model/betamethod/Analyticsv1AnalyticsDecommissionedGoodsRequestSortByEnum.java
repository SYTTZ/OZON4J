package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 排序类型: - 按日期的{@code DATE} ; - 按计算的{@code DISPOSAL_FEE}.
 */
public enum Analyticsv1AnalyticsDecommissionedGoodsRequestSortByEnum {

    DATE("DATE"),
    DISPOSAL_FEE("DISPOSAL_FEE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Analyticsv1AnalyticsDecommissionedGoodsRequestSortByEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Analyticsv1AnalyticsDecommissionedGoodsRequestSortByEnum fromValue(String value) {
        for (Analyticsv1AnalyticsDecommissionedGoodsRequestSortByEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
