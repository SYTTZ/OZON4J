package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum V1AnalyticsManageStocksRequestFilterStocktypesItem {

    STOCK_TYPE_VALID("STOCK_TYPE_VALID"),
    STOCK_TYPE_WAITING_DOCS("STOCK_TYPE_WAITING_DOCS"),
    STOCK_TYPE_EXPIRING("STOCK_TYPE_EXPIRING"),
    STOCK_TYPE_DEFECT("STOCK_TYPE_DEFECT");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1AnalyticsManageStocksRequestFilterStocktypesItem(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1AnalyticsManageStocksRequestFilterStocktypesItem fromValue(String value) {
        for (V1AnalyticsManageStocksRequestFilterStocktypesItem candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
