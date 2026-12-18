package io.github.syttz.ozon4j.model.performance.ad;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Место размещения рекламы
 */
public enum AdvcamptypePlacement {

    CAMPAIGN_PLACEMENT_INVALID("CAMPAIGN_PLACEMENT_INVALID"),
    CAMPAIGN_PLACEMENT_PDP("CAMPAIGN_PLACEMENT_PDP"),
    CAMPAIGN_PLACEMENT_SEARCH_AND_CATEGORY("CAMPAIGN_PLACEMENT_SEARCH_AND_CATEGORY"),
    CAMPAIGN_PLACEMENT_TOP_PROMOTION("CAMPAIGN_PLACEMENT_TOP_PROMOTION"),
    CAMPAIGN_PLACEMENT_TAKEOVER("CAMPAIGN_PLACEMENT_TAKEOVER");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    AdvcamptypePlacement(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static AdvcamptypePlacement fromValue(String value) {
        for (AdvcamptypePlacement candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
