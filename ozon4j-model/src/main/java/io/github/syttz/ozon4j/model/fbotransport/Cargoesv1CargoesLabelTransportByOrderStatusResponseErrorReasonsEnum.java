package io.github.syttz.ozon4j.model.fbotransport;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Cargoesv1CargoesLabelTransportByOrderStatusResponseErrorReasonsEnum {

    ORDER_NOT_FOUND("ORDER_NOT_FOUND"),
    OPERATION_NOT_FOUND("OPERATION_NOT_FOUND"),
    OPERATION_FAILED("OPERATION_FAILED"),
    ALL_SUPPLIES_SKIPPED("ALL_SUPPLIES_SKIPPED"),
    LABELS_COUNT_EXCEED("LABELS_COUNT_EXCEED"),
    UNDEFINED("UNDEFINED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Cargoesv1CargoesLabelTransportByOrderStatusResponseErrorReasonsEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Cargoesv1CargoesLabelTransportByOrderStatusResponseErrorReasonsEnum fromValue(String value) {
        for (Cargoesv1CargoesLabelTransportByOrderStatusResponseErrorReasonsEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
