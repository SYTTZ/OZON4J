package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 可能的地位: - {@code SUCCESS}  商品组合已改变, - {@code IN_PROGRESS}  商品组合在变化的过程中出现了错误.
 */
public enum SupplyOrderContentUpdateStatusResponseStatusEnum {

    SUCCESS("SUCCESS"),
    IN_PROGRESS("IN_PROGRESS"),
    ERROR("ERROR");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    SupplyOrderContentUpdateStatusResponseStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static SupplyOrderContentUpdateStatusResponseStatusEnum fromValue(String value) {
        for (SupplyOrderContentUpdateStatusResponseStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
