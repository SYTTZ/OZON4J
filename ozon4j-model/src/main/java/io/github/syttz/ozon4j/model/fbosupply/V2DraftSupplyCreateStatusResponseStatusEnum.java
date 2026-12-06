package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 供应申请的状态: - {@code UNSPECIFIED} 未确定, - {@code SUCCESS} 创建, - {@code IN_PROGRESS} 创建, - {@code FAILED} 未能创建.
 */
public enum V2DraftSupplyCreateStatusResponseStatusEnum {

    UNSPECIFIED("UNSPECIFIED"),
    SUCCESS("SUCCESS"),
    IN_PROGRESS("IN_PROGRESS"),
    FAILED("FAILED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V2DraftSupplyCreateStatusResponseStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V2DraftSupplyCreateStatusResponseStatusEnum fromValue(String value) {
        for (V2DraftSupplyCreateStatusResponseStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
