package io.github.syttz.ozon4j.model.selleractions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 活动停止的原因: - {@code UNSPECIFIED} 未确定; - {@code BUDGET_EXCEEDED} 预算已经结束; - {@code FAST_BUDGET_SPENDING} 预算在第一小时的快速支出; - {@code BUDGET_SPENDING_IS_CRAZY} 预算在短时间的快速支出.
 */
public enum ParameterAutoStopActionReasonEnum {

    UNSPECIFIED("UNSPECIFIED"),
    BUDGET_EXCEEDED("BUDGET_EXCEEDED"),
    FAST_BUDGET_SPENDING("FAST_BUDGET_SPENDING"),
    BUDGET_SPENDING_IS_CRAZY("BUDGET_SPENDING_IS_CRAZY");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ParameterAutoStopActionReasonEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ParameterAutoStopActionReasonEnum fromValue(String value) {
        for (ParameterAutoStopActionReasonEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
