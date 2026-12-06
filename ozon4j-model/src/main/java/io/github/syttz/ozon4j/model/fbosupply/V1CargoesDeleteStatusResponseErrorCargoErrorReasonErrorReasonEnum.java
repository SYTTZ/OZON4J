package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum V1CargoesDeleteStatusResponseErrorCargoErrorReasonErrorReasonEnum {

    CARGO_NOT_FOUND("CARGO_NOT_FOUND");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1CargoesDeleteStatusResponseErrorCargoErrorReasonErrorReasonEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1CargoesDeleteStatusResponseErrorCargoErrorReasonErrorReasonEnum fromValue(String value) {
        for (V1CargoesDeleteStatusResponseErrorCargoErrorReasonErrorReasonEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
