package io.github.syttz.ozon4j.model.performance.campaign;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Тип минимальной ставки
 */
public enum CamptypeCampaignTypeRate {

    CPO("CPO"),
    CPC("CPC"),
    CPC_TOP("CPC_TOP");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    CamptypeCampaignTypeRate(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static CamptypeCampaignTypeRate fromValue(String value) {
        for (CamptypeCampaignTypeRate candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
