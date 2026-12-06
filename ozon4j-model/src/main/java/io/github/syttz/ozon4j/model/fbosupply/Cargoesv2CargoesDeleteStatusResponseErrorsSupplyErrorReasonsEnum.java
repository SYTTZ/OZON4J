package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Cargoesv2CargoesDeleteStatusResponseErrorsSupplyErrorReasonsEnum {

    UNSPECIFIED("UNSPECIFIED"),
    SUPPLY_NOT_FOUND("SUPPLY_NOT_FOUND"),
    CANT_DELETE_ALL_CARGOES("CANT_DELETE_ALL_CARGOES"),
    SUPPLY_DOES_NOT_BELONG_TO_THE_CONTRACTOR("SUPPLY_DOES_NOT_BELONG_TO_THE_CONTRACTOR"),
    SUPPLY_DOES_NOT_BELONG_TO_THE_COMPANY("SUPPLY_DOES_NOT_BELONG_TO_THE_COMPANY"),
    SUPPLY_CARGOES_IS_FINALIZED("SUPPLY_CARGOES_IS_FINALIZED"),
    SUPPLY_CARGOES_LOCKED("SUPPLY_CARGOES_LOCKED"),
    OPERATION_NOT_FOUND("OPERATION_NOT_FOUND"),
    ETTN_IS_UPLOADED("ETTN_IS_UPLOADED"),
    CANT_DELETE_ALL_TRANSPORT_CARGOES("CANT_DELETE_ALL_TRANSPORT_CARGOES"),
    UNDEFINED("UNDEFINED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Cargoesv2CargoesDeleteStatusResponseErrorsSupplyErrorReasonsEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Cargoesv2CargoesDeleteStatusResponseErrorsSupplyErrorReasonsEnum fromValue(String value) {
        for (Cargoesv2CargoesDeleteStatusResponseErrorsSupplyErrorReasonsEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
