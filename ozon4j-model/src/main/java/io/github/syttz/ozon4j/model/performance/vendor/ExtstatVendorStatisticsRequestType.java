package io.github.syttz.ozon4j.model.performance.vendor;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Тип отчёта
 */
public enum ExtstatVendorStatisticsRequestType {

    TRAFFIC_SOURCES("TRAFFIC_SOURCES"),
    ORDERS("ORDERS");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ExtstatVendorStatisticsRequestType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ExtstatVendorStatisticsRequestType fromValue(String value) {
        for (ExtstatVendorStatisticsRequestType candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
