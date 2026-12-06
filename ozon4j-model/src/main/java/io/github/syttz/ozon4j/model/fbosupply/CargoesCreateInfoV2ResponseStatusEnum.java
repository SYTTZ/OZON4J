package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 货物位置形成状态: - {@code SUCCESS} 成功; - {@code IN_PROGRESS} 形成; - {@code FAILED} 在货物位置形成时发生错误.
 */
public enum CargoesCreateInfoV2ResponseStatusEnum {

    STATUS_UNSPECIFIED("STATUS_UNSPECIFIED"),
    SUCCESS("SUCCESS"),
    IN_PROGRESS("IN_PROGRESS"),
    FAILED("FAILED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    CargoesCreateInfoV2ResponseStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static CargoesCreateInfoV2ResponseStatusEnum fromValue(String value) {
        for (CargoesCreateInfoV2ResponseStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
