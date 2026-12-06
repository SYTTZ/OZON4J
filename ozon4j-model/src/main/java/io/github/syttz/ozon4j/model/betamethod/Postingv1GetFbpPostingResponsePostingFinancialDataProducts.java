package io.github.syttz.ozon4j.model.betamethod;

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
public class Postingv1GetFbpPostingResponsePostingFinancialDataProducts {

    /**
     * 股票的清单.
     */
    @JsonProperty("actions")
    private List<Postingv1GetFbpPostingResponsePostingFinancialDataProductsActions> actions;

    @JsonProperty("commissions_price")
    private MoneyMoneyComissions commissionsPrice;

    @JsonProperty("customer_price")
    private MoneyMoneyCustomerPrice customerPrice;

    /**
     * 价格包括折扣,商品卡上显示了色.
     */
    @JsonProperty("old_price")
    private Double oldPrice;

    @JsonProperty("posting_commission")
    private Postingv1GetFbpPostingResponsePostingFinancialDataProductsPostingCommission postingCommission;

    /**
     * 货物数量
     */
    @JsonProperty("quantity")
    private Long quantity;

    @JsonProperty("return_commission")
    private Postingv1GetFbpPostingResponsePostingFinancialDataProductsReturnCommission returnCommission;

    @JsonProperty("seller_price")
    private MoneyMoneySellerprice2 sellerPrice;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 百分比的折扣.
     */
    @JsonProperty("total_discount_percent")
    private Double totalDiscountPercent;

    /**
     * 现在我们要做什么?
     */
    @JsonProperty("total_discount_value")
    private Double totalDiscountValue;
}
