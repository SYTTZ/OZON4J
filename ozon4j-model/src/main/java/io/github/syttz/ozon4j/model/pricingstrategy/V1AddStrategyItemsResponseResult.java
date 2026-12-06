package io.github.syttz.ozon4j.model.pricingstrategy;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 这是一种方法的结果.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1AddStrategyItemsResponseResult {

    /**
     * 商品是错误的.
     */
    @JsonProperty("errors")
    private List<AddStrategyItemsResponseError> errors;

    /**
     * 商品数量有错误.
     */
    @JsonProperty("failed_product_count")
    private Integer failedProductCount;
}
