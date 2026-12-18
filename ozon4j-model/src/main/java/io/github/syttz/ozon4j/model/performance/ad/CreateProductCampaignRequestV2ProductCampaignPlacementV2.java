package io.github.syttz.ozon4j.model.performance.ad;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Место размещения продвигаемых товаров
 */
public enum CreateProductCampaignRequestV2ProductCampaignPlacementV2 {

    PLACEMENT_TOP_PROMOTION("PLACEMENT_TOP_PROMOTION"),
    PLACEMENT_INVALID("PLACEMENT_INVALID"),
    PLACEMENT_SEARCH_AND_CATEGORY("PLACEMENT_SEARCH_AND_CATEGORY");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    CreateProductCampaignRequestV2ProductCampaignPlacementV2(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static CreateProductCampaignRequestV2ProductCampaignPlacementV2 fromValue(String value) {
        for (CreateProductCampaignRequestV2ProductCampaignPlacementV2 candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
