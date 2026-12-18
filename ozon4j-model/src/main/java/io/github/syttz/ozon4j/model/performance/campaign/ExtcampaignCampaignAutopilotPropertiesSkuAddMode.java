package io.github.syttz.ozon4j.model.performance.campaign;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Разрешение на автоматическое добавление товаров категории, указанной в {@code categoryId}, в кампании со стратегией {@code MAX_VIEWS}
 */
public enum ExtcampaignCampaignAutopilotPropertiesSkuAddMode {

    PRODUCT_CAMPAIGN_SKU_ADD_MODE_UNKNOWN("PRODUCT_CAMPAIGN_SKU_ADD_MODE_UNKNOWN"),
    PRODUCT_CAMPAIGN_SKU_ADD_MODE_MANUAL("PRODUCT_CAMPAIGN_SKU_ADD_MODE_MANUAL"),
    PRODUCT_CAMPAIGN_SKU_ADD_MODE_AUTO("PRODUCT_CAMPAIGN_SKU_ADD_MODE_AUTO");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ExtcampaignCampaignAutopilotPropertiesSkuAddMode(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ExtcampaignCampaignAutopilotPropertiesSkuAddMode fromValue(String value) {
        for (ExtcampaignCampaignAutopilotPropertiesSkuAddMode candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
