package io.github.syttz.ozon4j.model.fbotransport;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Cargoesv1CargoesTransportCreateStatusResponseErrorReasonsEnum {

    SUPPLY_NOT_FOUND("SUPPLY_NOT_FOUND"),
    WAREHOUSE_LIMITS_EXCEED("WAREHOUSE_LIMITS_EXCEED"),
    SUPPLY_DOES_NOT_BELONG_TO_THE_CONTRACTOR("SUPPLY_DOES_NOT_BELONG_TO_THE_CONTRACTOR"),
    SUPPLY_DOES_NOT_BELONG_TO_THE_COMPANY("SUPPLY_DOES_NOT_BELONG_TO_THE_COMPANY"),
    PALLET_SUPPLY_CONTAINS_BOXES("PALLET_SUPPLY_CONTAINS_BOXES"),
    SUPPLY_CARGOES_IS_FINALIZED("SUPPLY_CARGOES_IS_FINALIZED"),
    SUPPLY_CARGOES_LOCKED("SUPPLY_CARGOES_LOCKED"),
    OPERATION_NOT_FOUND("OPERATION_NOT_FOUND"),
    ETTN_IS_UPLOADED("ETTN_IS_UPLOADED"),
    BOX_SUPPLY_CONTAINS_PALLETS("BOX_SUPPLY_CONTAINS_PALLETS"),
    UNDEFINED("UNDEFINED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Cargoesv1CargoesTransportCreateStatusResponseErrorReasonsEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Cargoesv1CargoesTransportCreateStatusResponseErrorReasonsEnum fromValue(String value) {
        for (Cargoesv1CargoesTransportCreateStatusResponseErrorReasonsEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
