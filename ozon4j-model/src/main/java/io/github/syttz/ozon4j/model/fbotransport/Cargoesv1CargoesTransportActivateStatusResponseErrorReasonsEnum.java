package io.github.syttz.ozon4j.model.fbotransport;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Cargoesv1CargoesTransportActivateStatusResponseErrorReasonsEnum {

    OPERATION_NOT_FOUND("OPERATION_NOT_FOUND"),
    SUPPLY_IS_FINALIZED("SUPPLY_IS_FINALIZED"),
    CAN_NOT_EDIT_TAG("CAN_NOT_EDIT_TAG"),
    UNDEFINED("UNDEFINED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Cargoesv1CargoesTransportActivateStatusResponseErrorReasonsEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Cargoesv1CargoesTransportActivateStatusResponseErrorReasonsEnum fromValue(String value) {
        for (Cargoesv1CargoesTransportActivateStatusResponseErrorReasonsEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
