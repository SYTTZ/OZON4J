package io.github.syttz.ozon4j.model.fbo;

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
public class PostingFinancialDataProduct {

    /**
     * 股票的清单.
     */
    @JsonProperty("actions")
    private List<String> actions;

    /**
     * 您的价格的货币.与个人办公室设置中的货币相匹配. 可能的值: - {@code RUB} 俄罗斯卢布, - {@code BYN} 白俄罗斯卢布, - {@code KZT}
     */
    @JsonProperty("currency_code")
    private String currencyCode;

    /**
     * 买家的货币代码.
     */
    @JsonProperty("customer_currency_code")
    private String customerCurrencyCode;

    /**
     * 商品佣金的规模.
     */
    @JsonProperty("commission_amount")
    private Double commissionAmount;

    /**
     * 百分比的佣金.
     */
    @JsonProperty("commission_percent")
    private Long commissionPercent;

    /**
     * 汇率代码,该货币是佣金的代码.
     */
    @JsonProperty("commissions_currency_code")
    private String commissionsCurrencyCode;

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
     * 价格为买家,包括卖家和Ozon的折扣.
     */
    @JsonProperty("customer_price")
    private Double customerPrice;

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
