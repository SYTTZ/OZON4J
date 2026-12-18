package io.github.syttz.ozon4j.model.performance.ad;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Тип минимального бюджета
 */
public enum CamptypeDynamicBudgetType {

    DYNAMIC_BUDGET_REQUIRED("DYNAMIC_BUDGET_REQUIRED"),
    DYNAMIC_BUDGET_RECOMMENDED("DYNAMIC_BUDGET_RECOMMENDED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    CamptypeDynamicBudgetType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static CamptypeDynamicBudgetType fromValue(String value) {
        for (CamptypeDynamicBudgetType candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
