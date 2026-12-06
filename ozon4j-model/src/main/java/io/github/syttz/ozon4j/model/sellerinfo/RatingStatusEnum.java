package io.github.syttz.ozon4j.model.sellerinfo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 评级状态: - {@code UNKNOWN} 未确定; - {@code OK} 好; - {@code WARNING} 需要注意的游标; - {@code CRITICAL} 危急.
 */
public enum RatingStatusEnum {

    UNKNOWN("UNKNOWN"),
    OK("OK"),
    WARNING("WARNING"),
    CRITICAL("CRITICAL");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    RatingStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static RatingStatusEnum fromValue(String value) {
        for (RatingStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
