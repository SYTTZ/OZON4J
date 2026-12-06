package io.github.syttz.ozon4j.model.draftdrop;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 周日: - {@code DAY_OF_WEEK_UNSPECIFIED} 未确定, - {@code MONDAY} 周一, - {@code TUESDAY} 周二, - {@code WEDNESDAY} 周三, - {@code THURSDAY} 周四, - {@code FRIDAY} 周五, - {@code SATURDAY} 周六, - {@code SUNDAY} 周日.
 */
public enum V1DayOfWeek {

    DAY_OF_WEEK_UNSPECIFIED("DAY_OF_WEEK_UNSPECIFIED"),
    MONDAY("MONDAY"),
    TUESDAY("TUESDAY"),
    WEDNESDAY("WEDNESDAY"),
    THURSDAY("THURSDAY"),
    FRIDAY("FRIDAY"),
    SATURDAY("SATURDAY"),
    SUNDAY("SUNDAY");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1DayOfWeek(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1DayOfWeek fromValue(String value) {
        for (V1DayOfWeek candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
