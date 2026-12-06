package io.github.syttz.ozon4j.model.fbotransport;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Cargoesv1CargoesTransportBindStatusResponseErrorReasonsEnum {

    OPERATION_NOT_FOUND("OPERATION_NOT_FOUND"),
    OPERATION_FAILED("OPERATION_FAILED"),
    SUPPLY_NOT_FOUND("SUPPLY_NOT_FOUND"),
    SUPPLY_DOES_NOT_BELONG_TO_COMPANY("SUPPLY_DOES_NOT_BELONG_TO_COMPANY"),
    SUPPLY_DOES_NOT_BELONG_TO_CONTRACTOR("SUPPLY_DOES_NOT_BELONG_TO_CONTRACTOR"),
    TRANSPORT_CARGOES_NOT_ENABLED_FOR_SUPPLY("TRANSPORT_CARGOES_NOT_ENABLED_FOR_SUPPLY"),
    INVALID_SUPPLY_STATE("INVALID_SUPPLY_STATE"),
    SUPPLY_IS_FINALIZED("SUPPLY_IS_FINALIZED"),
    CARGO_IDS_NOT_FOUND("CARGO_IDS_NOT_FOUND"),
    TRANSPORT_CARGO_IDS_NOT_FOUND("TRANSPORT_CARGO_IDS_NOT_FOUND"),
    ETTN_IS_UPLOADED("ETTN_IS_UPLOADED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Cargoesv1CargoesTransportBindStatusResponseErrorReasonsEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Cargoesv1CargoesTransportBindStatusResponseErrorReasonsEnum fromValue(String value) {
        for (Cargoesv1CargoesTransportBindStatusResponseErrorReasonsEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
