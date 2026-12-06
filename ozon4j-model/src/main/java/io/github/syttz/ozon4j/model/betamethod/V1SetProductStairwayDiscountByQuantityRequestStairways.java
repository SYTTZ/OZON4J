package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于特定商品的数量折扣信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1SetProductStairwayDiscountByQuantityRequestStairways {

    /**
     * 要启用折扣，请传 {@code true}
     */
    @JsonProperty("enabled")
    private Boolean enabled;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    @JsonProperty("stairway")
    private V1SetProductStairwayDiscountByQuantityRequestStairwaysStairway stairway;
}
