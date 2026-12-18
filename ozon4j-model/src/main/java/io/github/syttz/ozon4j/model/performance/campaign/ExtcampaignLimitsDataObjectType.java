package io.github.syttz.ozon4j.model.performance.campaign;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Тип инструмента
 */
public enum ExtcampaignLimitsDataObjectType {

    SKU("SKU"),
    SEARCH_PROMO("SEARCH_PROMO");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ExtcampaignLimitsDataObjectType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ExtcampaignLimitsDataObjectType fromValue(String value) {
        for (ExtcampaignLimitsDataObjectType candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
