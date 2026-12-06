package io.github.syttz.ozon4j.model.analyticsapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum V1AnalyticsStocksRequestItemtagsItem {

    ITEM_ATTRIBUTE_NONE("ITEM_ATTRIBUTE_NONE"),
    ECONOM("ECONOM"),
    NOVEL("NOVEL"),
    DISCOUNT("DISCOUNT"),
    FBS_RETURN("FBS_RETURN"),
    SUPER("SUPER"),
    MARKABLE("MARKABLE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1AnalyticsStocksRequestItemtagsItem(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1AnalyticsStocksRequestItemtagsItem fromValue(String value) {
        for (V1AnalyticsStocksRequestItemtagsItem candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
