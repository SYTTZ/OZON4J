package io.github.syttz.ozon4j.model.pricesstocks;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品价格.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ItemPricev5 {

    /**
     * 如果产品自动使用股票已 включена，则为 {@code true}
     */
    @JsonProperty("auto_action_enabled")
    private Boolean autoActionEnabled;

    /**
     * 如果商品的自动补充在股票中包括，则为 {@code true}
     */
    @JsonProperty("auto_add_to_ozon_actions_list_enabled")
    private Boolean autoAddToOzonActionsListEnabled;

    /**
     * 您的价格的货币. 与个人办公室设置中的货币相匹配. 可能的值: - {@code RUB}  俄罗斯卢布, - {@code BYN}  白俄罗斯卢布, - {@code KZT}
     */
    @JsonProperty("currency_code")
    private String currencyCode;

    @JsonProperty("declared_price")
    private io.github.syttz.ozon4j.model.productapi.ProductDeclaredPriceMoney declaredPrice;

    /**
     * 卖家股票的限额价格不包括Ozon的额外折扣,
     */
    @JsonProperty("marketing_seller_price")
    private Double marketingSellerPrice;

    /**
     * 商品价格的低值值,是股票的自动使用,股票的自动补充和价格策略.
     */
    @JsonProperty("min_price")
    private Double minPrice;

    /**
     * 商品的价值.
     */
    @JsonProperty("net_price")
    private Double netPrice;

    /**
     * 买家认为价格是色的,应该是{@code price}以上.
     */
    @JsonProperty("old_price")
    private Double oldPrice;

    /**
     * 没有股票的商品价格,我们不会提高买家价格.
     */
    @JsonProperty("price")
    private Double price;

    /**
     * 卖家的价格是合同的价格,如果没有合同,
     */
    @JsonProperty("retail_price")
    private Double retailPrice;

    /**
     * 商品的增值税率.
     */
    @JsonProperty("vat")
    private Double vat;
}
