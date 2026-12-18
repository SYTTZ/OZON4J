package io.github.syttz.ozon4j.model.performance.ad;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Стратегия, которая используется для кампании
 */
public enum ExtcampaignCampaignProductAutopilotStrategy {

    MAX_CLICKS("MAX_CLICKS"),
    TOP_MAX_CLICKS("TOP_MAX_CLICKS"),
    TARGET_BIDS("TARGET_BIDS"),
    TOP_PROMOTION("TOP_PROMOTION"),
    TARGET_CIR("TARGET_CIR");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ExtcampaignCampaignProductAutopilotStrategy(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ExtcampaignCampaignProductAutopilotStrategy fromValue(String value) {
        for (ExtcampaignCampaignProductAutopilotStrategy candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
