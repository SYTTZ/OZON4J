package io.github.syttz.ozon4j.model.betamethod;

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
public class Financev1GetFinanceAccrualPostingsResponsePostingAccrualsAccrual {

    /**
     * 计算日期.
     *
     * 格式： YYYY-MM-DD
     */
    @JsonProperty("accrual_date")
    private String accrualDate;

    @JsonProperty("accrued")
    private MoneyMoneyAccrued accrued;

    /**
     * 商品的数量.
     */
    @JsonProperty("quantity")
    private Integer quantity;

    @JsonProperty("seller_price")
    private MoneyMoneySellerPrice sellerPrice;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 通过 [/v1/finance/accrual/types] (#operation/GetFinanceAccrualTypes) 获得一个计算类型的标识符.
     */
    @JsonProperty("type_id")
    private Integer typeId;
}
