package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1GetProductStairwayDiscountByQuantityResponseStairways {

    /**
     * 如果加入数量上的折扣，则为 {@code true}
     */
    @JsonProperty("enabled")
    private Boolean enabled;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    @JsonProperty("stairway")
    private V1GetProductStairwayDiscountByQuantityResponseStairwaysStairway stairway;

    @JsonProperty("status")
    private StatusEnum status;
}
