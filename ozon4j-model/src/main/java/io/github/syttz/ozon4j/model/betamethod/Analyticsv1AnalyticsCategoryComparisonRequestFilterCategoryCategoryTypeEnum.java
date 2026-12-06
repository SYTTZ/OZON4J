package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 答案是回复了类目内小类目的信息. 答案是回复了类目内小类目的信息.
 */
public enum Analyticsv1AnalyticsCategoryComparisonRequestFilterCategoryCategoryTypeEnum {

    CATEGORY_3("CATEGORY_3"),
    CATEGORY_2("CATEGORY_2"),
    CATEGORY_1("CATEGORY_1");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Analyticsv1AnalyticsCategoryComparisonRequestFilterCategoryCategoryTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Analyticsv1AnalyticsCategoryComparisonRequestFilterCategoryCategoryTypeEnum fromValue(String value) {
        for (Analyticsv1AnalyticsCategoryComparisonRequestFilterCategoryCategoryTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
