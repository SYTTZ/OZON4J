package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 星期天: - {@code UNSPECIFIED} 未确定; - {@code MONDAY} 周一; - {@code TUESDAY} 周二; - {@code WEDNESDAY} 周三; - {@code THURSDAY} 周四; - {@code FRIDAY} 周五; - {@code SATURDAY} 周六; - {@code SUNDAY} 周日.
 */
public enum V1WarehouseRfbsReturnPointListResponsePointsWorkingDaysDayEnum {

    UNSPECIFIED("UNSPECIFIED"),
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

    V1WarehouseRfbsReturnPointListResponsePointsWorkingDaysDayEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1WarehouseRfbsReturnPointListResponsePointsWorkingDaysDayEnum fromValue(String value) {
        for (V1WarehouseRfbsReturnPointListResponsePointsWorkingDaysDayEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
