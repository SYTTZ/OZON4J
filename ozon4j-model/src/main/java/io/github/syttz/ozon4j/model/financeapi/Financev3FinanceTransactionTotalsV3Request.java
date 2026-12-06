package io.github.syttz.ozon4j.model.financeapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 以下字段组至少提供一组：`posting_number`；`date`。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Financev3FinanceTransactionTotalsV3Request {

    @JsonProperty("date")
    private FinanceTransactionTotalsV3RequestDate date;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 运营类型: - {@code all} 所有, - {@code orders} 订单, - {@code returns} 退款和取消, - {@code services} 服务费, - {@code compensation} 补偿, - {@code transferDelivery} 运输成本, - {@code other} 等.
     */
    @JsonProperty("transaction_type")
    private String transactionType;
}
