package io.github.syttz.ozon4j.model.analyticsapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum V1AnalyticsStocksRequestPlacementzoneItem {

    PLACEMENT_ZONE_NONE("PLACEMENT_ZONE_NONE"),
    CLOSED_ZONE("CLOSED_ZONE"),
    DANGEROUS_GOOD("DANGEROUS_GOOD"),
    PRODUCTS_PLUS_17("PRODUCTS_PLUS_17"),
    SORT("SORT"),
    NON_SORT_MEZ("NON_SORT_MEZ"),
    OVERSIZE("OVERSIZE"),
    JEWELRY("JEWELRY"),
    UNRESOLVED("UNRESOLVED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1AnalyticsStocksRequestPlacementzoneItem(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1AnalyticsStocksRequestPlacementzoneItem fromValue(String value) {
        for (V1AnalyticsStocksRequestPlacementzoneItem candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
