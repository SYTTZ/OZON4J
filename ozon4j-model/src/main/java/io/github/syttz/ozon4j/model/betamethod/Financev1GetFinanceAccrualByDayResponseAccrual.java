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
public class Financev1GetFinanceAccrualByDayResponseAccrual {

    @JsonProperty("accrued_category")
    private Financev1GetFinanceAccrualByDayResponseAccrualAccruedCategoryEnum accruedCategory;

    @JsonProperty("container_fees")
    private Financev1GetFinanceAccrualByDayResponseAccrualContainerFees containerFees;

    /**
     * 计算日期.
     *
     * 格式： YYYY-MM-DD
     */
    @JsonProperty("date")
    private String date;

    @JsonProperty("item_fees")
    private Financev1GetFinanceAccrualByDayResponseAccrualItemFees itemFees;

    @JsonProperty("non_item_fee")
    private Financev1GetFinanceAccrualByDayResponseAccrualNonItemFee nonItemFee;

    @JsonProperty("posting")
    private Financev1GetFinanceAccrualByDayResponseAccrualPosting posting;

    @JsonProperty("total_amount")
    private MoneyMoneyTotalAmount totalAmount;

    /**
     * 计算标识器.
     */
    @JsonProperty("accrual_id")
    private Long accrualId;

    /**
     * 订单或服务的标识符,例如发货号码或广告合同号码.
     */
    @JsonProperty("unit_number")
    private String unitNumber;
}
