package io.github.syttz.ozon4j.model.performance.campaign;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Режим создания и управления товарной рекламной кампанией
 */
public enum ExtcampaignCampaignInListProductCampaignMode {

    PRODUCT_CAMPAIGN_MODE_AUTO("PRODUCT_CAMPAIGN_MODE_AUTO"),
    PRODUCT_CAMPAIGN_MODE_MANUAL("PRODUCT_CAMPAIGN_MODE_MANUAL");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ExtcampaignCampaignInListProductCampaignMode(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ExtcampaignCampaignInListProductCampaignMode fromValue(String value) {
        for (ExtcampaignCampaignInListProductCampaignMode candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
