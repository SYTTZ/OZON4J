package io.github.syttz.ozon4j.model.reportapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 详细的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class FinanceCashFlowStatementListResponseDetails {

    /**
     * 时间的平衡.
     */
    @JsonProperty("begin_balance_amount")
    private Double beginBalanceAmount;

    /**
     * 这是一种方法的结果.
     */
    @JsonProperty("delivery")
    private DetailsDeliveryDetails delivery;

    /**
     * 期内应支付的金额.
     */
    @JsonProperty("invoice_transfer")
    private Double invoiceTransfer;

    /**
     * 借款合同的转换.
     */
    @JsonProperty("loan")
    private Double loan;

    /**
     * 按期付出.
     */
    @JsonProperty("payments")
    private DetailsPayment payments;

    /**
     * 时间.
     */
    @JsonProperty("period")
    private V3FinanceCashFlowStatementListResponsePeriod period;

    @JsonProperty("return")
    private DetailsReturnDetails return_;

    /**
     * 根据rFBS的计算.
     */
    @JsonProperty("rfbs")
    private DetailsRfbsDetails rfbs;

    /**
     * 服务.
     */
    @JsonProperty("services")
    private DetailsService services;

    /**
     * 补偿和其他费用.
     */
    @JsonProperty("others")
    private DetailsOthers others;

    /**
     * 时间结束时的平衡.
     */
    @JsonProperty("end_balance_amount")
    private Double endBalanceAmount;
}
