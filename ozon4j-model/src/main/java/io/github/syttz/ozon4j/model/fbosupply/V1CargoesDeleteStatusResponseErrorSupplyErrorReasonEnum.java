package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum V1CargoesDeleteStatusResponseErrorSupplyErrorReasonEnum {

    SUPPLY_NOT_FOUND("SUPPLY_NOT_FOUND"),
    CANT_DELETE_ALL_CARGOES("CANT_DELETE_ALL_CARGOES"),
    SUPPLY_DOES_NOT_BELONG_TO_THE_CONTRACTOR("SUPPLY_DOES_NOT_BELONG_TO_THE_CONTRACTOR"),
    SUPPLY_DOES_NOT_BELONG_TO_THE_COMPANY("SUPPLY_DOES_NOT_BELONG_TO_THE_COMPANY"),
    SUPPLY_CARGOES_IS_FINALIZED("SUPPLY_CARGOES_IS_FINALIZED"),
    SUPPLY_CARGOES_LOCKED("SUPPLY_CARGOES_LOCKED"),
    OPERATION_NOT_FOUND("OPERATION_NOT_FOUND");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1CargoesDeleteStatusResponseErrorSupplyErrorReasonEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1CargoesDeleteStatusResponseErrorSupplyErrorReasonEnum fromValue(String value) {
        for (V1CargoesDeleteStatusResponseErrorSupplyErrorReasonEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
