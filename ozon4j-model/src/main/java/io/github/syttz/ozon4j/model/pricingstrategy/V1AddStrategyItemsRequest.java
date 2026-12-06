package io.github.syttz.ozon4j.model.pricingstrategy;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1AddStrategyItemsRequest {

    /**
     * 子系统中的商品标识符列表 {@code product_id}. 最多数量  50.
     */
    @JsonProperty("product_id")
    private List<Long> productId;

    /**
     * 战略标识符.
     */
    @JsonProperty("strategy_id")
    private String strategyId;
}
