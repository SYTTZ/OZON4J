package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Analyticsv1AnalyticsCategoryComparisonRequestFilterClothingForEnum {

    MALE("MALE"),
    FEMALE("FEMALE"),
    BOYS("BOYS"),
    GIRLS("GIRLS");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Analyticsv1AnalyticsCategoryComparisonRequestFilterClothingForEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Analyticsv1AnalyticsCategoryComparisonRequestFilterClothingForEnum fromValue(String value) {
        for (Analyticsv1AnalyticsCategoryComparisonRequestFilterClothingForEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
