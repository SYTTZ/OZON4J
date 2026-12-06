package io.github.syttz.ozon4j.model.selleractions;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 以下字段组至少提供一组：`action_price`；`discount_percent`。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1SellerActionsProductsAddRequestProduct {

    /**
     * 如果传递不整数,价格会大大圆.
     */
    @JsonProperty("action_price")
    private Double actionPrice;

    @JsonProperty("currency")
    private ProductCurrencyEnum currency;

    /**
     * 如果您选择了股票机械 折或 折的促销代码,并获得了{@code actions.action_parameters.discount_type = PERCENT},请按 [/v1/seller-actions/list](#operation/SellerActionsList) 设置.
     */
    @JsonProperty("discount_percent")
    private Double discountPercent;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;
}
