package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 收费和价格.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Financev1GetFinanceAccrualByDayResponseAccrualPostingProductCommission {

    @JsonProperty("bonus")
    private MoneyMoneyBonus bonus;

    @JsonProperty("coinvestment")
    private MoneyMoneyCoinvestment coinvestment;

    @JsonProperty("commission")
    private MoneyMoneyCommission commission;

    /**
     * 销售额的比例.
     */
    @JsonProperty("commission_ratio")
    private String commissionRatio;

    @JsonProperty("sale_amount")
    private MoneyMoneySaleAmount saleAmount;

    @JsonProperty("sale_commission")
    private MoneyMoneySaleCommission saleCommission;

    @JsonProperty("sale_price")
    private MoneyMoneySalePrice salePrice;

    @JsonProperty("seller_price")
    private MoneyMoneySellerPrice sellerPrice;
}
