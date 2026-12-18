package io.github.syttz.ozon4j.model.performance.vendor;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Статус формирования отчёта
 */
public enum ExtstatVendorStatisticsResponseState {

    NOT_STARTED("NOT_STARTED"),
    IN_PROGRESS("IN_PROGRESS"),
    OK("OK"),
    ERROR("ERROR"),
    TIMEOUT("TIMEOUT"),
    CANCEL("CANCEL");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ExtstatVendorStatisticsResponseState(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ExtstatVendorStatisticsResponseState fromValue(String value) {
        for (ExtstatVendorStatisticsResponseState candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
