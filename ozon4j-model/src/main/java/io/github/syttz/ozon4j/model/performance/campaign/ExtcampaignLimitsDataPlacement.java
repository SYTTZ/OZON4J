package io.github.syttz.ozon4j.model.performance.campaign;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Тип кампании
 */
public enum ExtcampaignLimitsDataPlacement {

    CAMPAIGN_PLACEMENT_SEARCH_AND_CATEGORY("CAMPAIGN_PLACEMENT_SEARCH_AND_CATEGORY"),
    CAMPAIGN_PLACEMENT_TOP_PROMOTION("CAMPAIGN_PLACEMENT_TOP_PROMOTION"),
    CAMPAIGN_PLACEMENT_OVERTOP("CAMPAIGN_PLACEMENT_OVERTOP");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ExtcampaignLimitsDataPlacement(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ExtcampaignLimitsDataPlacement fromValue(String value) {
        for (ExtcampaignLimitsDataPlacement candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
