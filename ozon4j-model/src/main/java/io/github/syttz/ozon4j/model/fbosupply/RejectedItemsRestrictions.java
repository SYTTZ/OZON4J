package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 限制.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class RejectedItemsRestrictions {

    /**
     * 限制原因: - {@code UNKNOWN} 未知类型; - {@code SKU_HAS_NO_SALES} 商品未出售; - {@code SKU_HAS_QUANTITY_LIMIT} 商品数量限制.
     */
    @JsonProperty("reasons_restrictions")
    private List<RestrictionsReasonEnum> reasonsRestrictions;

    /**
     * 商品未销售的数天.
     */
    @JsonProperty("sku_has_no_sales_in_days")
    private Integer skuHasNoSalesInDays;

    /**
     * 商品量限制.
     */
    @JsonProperty("sku_quantity_limit")
    private Integer skuQuantityLimit;
}
