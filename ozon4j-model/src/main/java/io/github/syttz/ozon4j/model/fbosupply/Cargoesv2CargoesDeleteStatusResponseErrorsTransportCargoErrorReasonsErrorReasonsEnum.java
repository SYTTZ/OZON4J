package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Cargoesv2CargoesDeleteStatusResponseErrorsTransportCargoErrorReasonsErrorReasonsEnum {

    UNSPECIFIED("UNSPECIFIED"),
    CARGO_NOT_FOUND("CARGO_NOT_FOUND");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Cargoesv2CargoesDeleteStatusResponseErrorsTransportCargoErrorReasonsErrorReasonsEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Cargoesv2CargoesDeleteStatusResponseErrorsTransportCargoErrorReasonsErrorReasonsEnum fromValue(String value) {
        for (Cargoesv2CargoesDeleteStatusResponseErrorsTransportCargoErrorReasonsErrorReasonsEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
