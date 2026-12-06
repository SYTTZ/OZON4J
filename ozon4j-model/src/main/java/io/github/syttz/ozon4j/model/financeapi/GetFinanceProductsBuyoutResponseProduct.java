package io.github.syttz.ozon4j.model.financeapi;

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
public class GetFinanceProductsBuyoutResponseProduct {

    /**
     * 额外的费用.
     */
    @JsonProperty("amount")
    private Double amount;

    /**
     * 商品的退税价格.
     */
    @JsonProperty("buyout_price")
    private Double buyoutPrice;

    /**
     * 按类目的折扣,以百分比.
     */
    @JsonProperty("deduction_by_category_percent")
    private Double deductionByCategoryPercent;

    /**
     * 商品名称.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 商品的数量.
     */
    @JsonProperty("quantity")
    private Integer quantity;

    /**
     * 卖家的价格,包括折扣.
     */
    @JsonProperty("seller_price_per_instance")
    private Double sellerPricePerInstance;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 商品的增值税率是利息.
     */
    @JsonProperty("vat_percent")
    private Integer vatPercent;
}
