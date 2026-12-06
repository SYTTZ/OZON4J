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
public class V1GetProductStairwayDiscountByQuantityResponseStairwaysStairwayStep {

    /**
     * 利息的比例.
     */
    @JsonProperty("discount")
    private Long discount;

    /**
     * 订购的商品数量,用于使用折扣.
     */
    @JsonProperty("quantity")
    private Long quantity;

    /**
     * 现在,我们要做什么?
     */
    @JsonProperty("step")
    private Long step;
}
