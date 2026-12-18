package io.github.syttz.ozon4j.model.performance.campaign;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Место размещения продвигаемых товаров
 */
public enum ExtcampaignProductCampaignInListPlacement {

    PLACEMENT_INVALID("PLACEMENT_INVALID"),
    PLACEMENT_PDP("PLACEMENT_PDP"),
    PLACEMENT_SEARCH_AND_CATEGORY("PLACEMENT_SEARCH_AND_CATEGORY"),
    PLACEMENT_TOP_PROMOTION("PLACEMENT_TOP_PROMOTION"),
    PLACEMENT_OVERTOP("PLACEMENT_OVERTOP"),
    PLACEMENT_TAKEOVER("PLACEMENT_TAKEOVER"),
    PLACEMENT_TILE_MAIN("PLACEMENT_TILE_MAIN");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ExtcampaignProductCampaignInListPlacement(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ExtcampaignProductCampaignInListPlacement fromValue(String value) {
        for (ExtcampaignProductCampaignInListPlacement candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
