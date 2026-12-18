package io.github.syttz.ozon4j.model.performance.ad;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Стратегия, которая будет использоваться для кампании
 */
public enum CamptypeDBproductAutopilotStrategy {

    MAX_CLICKS("MAX_CLICKS"),
    TOP_MAX_CLICKS("TOP_MAX_CLICKS"),
    TARGET_BIDS("TARGET_BIDS"),
    NO_AUTO_STRATEGY("NO_AUTO_STRATEGY");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    CamptypeDBproductAutopilotStrategy(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static CamptypeDBproductAutopilotStrategy fromValue(String value) {
        for (CamptypeDBproductAutopilotStrategy candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
