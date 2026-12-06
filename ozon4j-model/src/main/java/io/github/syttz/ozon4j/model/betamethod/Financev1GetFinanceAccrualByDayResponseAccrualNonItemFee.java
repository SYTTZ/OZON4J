package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 没有商品的卖家计算.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Financev1GetFinanceAccrualByDayResponseAccrualNonItemFee {

    @JsonProperty("accrued")
    private MoneyMoneyAccrued accrued;

    /**
     * 通过 [/v1/finance/accrual/types] (#operation/GetFinanceAccrualTypes) 获得一个计算类型的标识符.
     */
    @JsonProperty("type_id")
    private Integer typeId;
}
