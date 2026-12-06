package io.github.syttz.ozon4j.model.analyticsapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum V1AnalyticsStocksRequestTurnovergradesItem {

    TURNOVER_GRADE_NONE("TURNOVER_GRADE_NONE"),
    DEFICIT("DEFICIT"),
    POPULAR("POPULAR"),
    ACTUAL("ACTUAL"),
    SURPLUS("SURPLUS"),
    NO_SALES("NO_SALES"),
    WAS_NO_SALES("WAS_NO_SALES"),
    RESTRICTED_NO_SALES("RESTRICTED_NO_SALES"),
    COLLECTING_DATA("COLLECTING_DATA"),
    WAITING_FOR_SUPPLY("WAITING_FOR_SUPPLY"),
    WAS_DEFICIT("WAS_DEFICIT"),
    WAS_POPULAR("WAS_POPULAR"),
    WAS_ACTUAL("WAS_ACTUAL"),
    WAS_SURPLUS("WAS_SURPLUS");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1AnalyticsStocksRequestTurnovergradesItem(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1AnalyticsStocksRequestTurnovergradesItem fromValue(String value) {
        for (V1AnalyticsStocksRequestTurnovergradesItem candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
