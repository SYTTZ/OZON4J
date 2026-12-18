package io.github.syttz.ozon4j.model.performance.ad;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Стратегия, которая будет использоваться для кампании
 */
public enum CamptypeProductAutopilotStrategyCPC {

    MAX_CLICKS("MAX_CLICKS"),
    TOP_MAX_CLICKS("TOP_MAX_CLICKS"),
    TARGET_BIDS("TARGET_BIDS"),
    TOP_PROMOTION("TOP_PROMOTION"),
    TARGET_CIR("TARGET_CIR");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    CamptypeProductAutopilotStrategyCPC(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static CamptypeProductAutopilotStrategyCPC fromValue(String value) {
        for (CamptypeProductAutopilotStrategyCPC candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
