package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 获取状态: - {@code UNSPECIFIED} 未确定, - {@code FULL_AVAILABLE} 可用, - {@code PARTIAL_AVAILABLE} 部分可用, - {@code NOT_AVAILABLE} 不可用.
 */
public enum AvailabilityStatusStateEnum {

    UNSPECIFIED("UNSPECIFIED"),
    FULL_AVAILABLE("FULL_AVAILABLE"),
    PARTIAL_AVAILABLE("PARTIAL_AVAILABLE"),
    NOT_AVAILABLE("NOT_AVAILABLE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    AvailabilityStatusStateEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static AvailabilityStatusStateEnum fromValue(String value) {
        for (AvailabilityStatusStateEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
