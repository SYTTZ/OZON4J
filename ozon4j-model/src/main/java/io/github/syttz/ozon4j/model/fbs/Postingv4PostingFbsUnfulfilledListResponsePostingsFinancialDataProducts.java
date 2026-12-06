package io.github.syttz.ozon4j.model.fbs;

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
public class Postingv4PostingFbsUnfulfilledListResponsePostingsFinancialDataProducts {

    /**
     * 股票的清单.
     */
    @JsonProperty("actions")
    private List<String> actions;

    @JsonProperty("commission")
    private Postingv4PostingFbsUnfulfilledListResponsePostingsFinancialDataProductsCommission commission;

    @JsonProperty("customer_price")
    private io.github.syttz.ozon4j.model.fbo.MoneypostingMoney customerPrice;

    /**
     * 价格包括折扣,商品卡上显示了色.
     */
    @JsonProperty("old_price")
    private Double oldPrice;

    /**
     * 卖家的钱.
     */
    @JsonProperty("payout")
    private Double payout;

    /**
     * 商品价格包括股票,除了股票,在Ozon的账户上.
     */
    @JsonProperty("price")
    private Double price;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * 货物数量
     */
    @JsonProperty("quantity")
    private Long quantity;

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
