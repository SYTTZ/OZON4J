package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum V1CargoesLabelCreateErrorsErrorReason {

    INVALID_STATE("INVALID_STATE"),
    OPERATION_NOT_FOUND("OPERATION_NOT_FOUND"),
    OPERATION_FAILED("OPERATION_FAILED"),
    SUPPLY_NOT_BELONG_CONTRACTOR("SUPPLY_NOT_BELONG_CONTRACTOR"),
    SUPPLY_NOT_BELONG_COMPANY("SUPPLY_NOT_BELONG_COMPANY"),
    SUPPLY_IS_EMPTY("SUPPLY_IS_EMPTY"),
    CARGOES_NOT_FOUND("CARGOES_NOT_FOUND");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1CargoesLabelCreateErrorsErrorReason(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1CargoesLabelCreateErrorsErrorReason fromValue(String value) {
        for (V1CargoesLabelCreateErrorsErrorReason candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
