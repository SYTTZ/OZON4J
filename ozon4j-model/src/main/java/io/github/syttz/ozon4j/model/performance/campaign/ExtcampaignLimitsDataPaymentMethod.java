package io.github.syttz.ozon4j.model.performance.campaign;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Способ оплаты
 */
public enum ExtcampaignLimitsDataPaymentMethod {

    CPO("CPO"),
    CPC("CPC"),
    CPM("CPM");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ExtcampaignLimitsDataPaymentMethod(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ExtcampaignLimitsDataPaymentMethod fromValue(String value) {
        for (ExtcampaignLimitsDataPaymentMethod candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
