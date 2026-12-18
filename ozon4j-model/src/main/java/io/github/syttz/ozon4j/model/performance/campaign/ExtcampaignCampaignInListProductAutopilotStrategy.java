package io.github.syttz.ozon4j.model.performance.campaign;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Стратегия, которая используется для кампании
 */
public enum ExtcampaignCampaignInListProductAutopilotStrategy {

    MAX_VIEWS("MAX_VIEWS"),
    MAX_CLICKS("MAX_CLICKS"),
    TOP_MAX_CLICKS("TOP_MAX_CLICKS"),
    NO_AUTO_STRATEGY("NO_AUTO_STRATEGY"),
    TAKEOVER("TAKEOVER"),
    TOP_PROMOTION("TOP_PROMOTION"),
    TARGET_BIDS("TARGET_BIDS"),
    TARGET_CIR("TARGET_CIR");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ExtcampaignCampaignInListProductAutopilotStrategy(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ExtcampaignCampaignInListProductAutopilotStrategy fromValue(String value) {
        for (ExtcampaignCampaignInListProductAutopilotStrategy candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
