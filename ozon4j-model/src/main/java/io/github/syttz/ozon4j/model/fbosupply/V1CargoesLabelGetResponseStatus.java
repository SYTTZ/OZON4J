package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 标签形成状态: - {@code SUCCESS} 准备好. - {@code IN_PROGRESS} 形成. - {@code FAILED} 形成时的错误.
 */
public enum V1CargoesLabelGetResponseStatus {

    SUCCESS("SUCCESS"),
    IN_PROGRESS("IN_PROGRESS"),
    FAILED("FAILED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1CargoesLabelGetResponseStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1CargoesLabelGetResponseStatus fromValue(String value) {
        for (V1CargoesLabelGetResponseStatus candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
