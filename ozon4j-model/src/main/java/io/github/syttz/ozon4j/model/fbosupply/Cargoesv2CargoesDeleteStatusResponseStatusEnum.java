package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 移除货物位置的状态: - {@code UNSPECIFIED} 未确定; - {@code SUCCESS}  货物位置被移除; - {@code IN_PROGRESS}  货物位置在移除过程中; - {@code ERROR} 在移除货物位置时出现错误.
 */
public enum Cargoesv2CargoesDeleteStatusResponseStatusEnum {

    UNSPECIFIED("UNSPECIFIED"),
    SUCCESS("SUCCESS"),
    IN_PROGRESS("IN_PROGRESS"),
    FAILED("FAILED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Cargoesv2CargoesDeleteStatusResponseStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Cargoesv2CargoesDeleteStatusResponseStatusEnum fromValue(String value) {
        for (Cargoesv2CargoesDeleteStatusResponseStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
