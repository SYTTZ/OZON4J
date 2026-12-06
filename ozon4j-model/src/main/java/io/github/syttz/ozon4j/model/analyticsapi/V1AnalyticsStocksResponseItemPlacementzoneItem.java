package io.github.syttz.ozon4j.model.analyticsapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum V1AnalyticsStocksResponseItemPlacementzoneItem {

    UNSPECIFIED("UNSPECIFIED"),
    CLOSED_ZONE("CLOSED_ZONE"),
    DANGEROUS_GOOD("DANGEROUS_GOOD"),
    PRODUCTS("PRODUCTS"),
    SORT("SORT"),
    NON_SORT("NON_SORT"),
    OVERSIZE("OVERSIZE"),
    JEWELRY("JEWELRY"),
    UNRESOLVED("UNRESOLVED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1AnalyticsStocksResponseItemPlacementzoneItem(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1AnalyticsStocksResponseItemPlacementzoneItem fromValue(String value) {
        for (V1AnalyticsStocksResponseItemPlacementzoneItem candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
