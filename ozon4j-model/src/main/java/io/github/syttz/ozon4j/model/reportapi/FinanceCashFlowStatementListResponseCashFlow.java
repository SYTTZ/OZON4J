package io.github.syttz.ozon4j.model.reportapi;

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
public class FinanceCashFlowStatementListResponseCashFlow {

    @JsonProperty("period")
    private V3FinanceCashFlowStatementListResponsePeriod period;

    /**
     * 销售商品价格总量
     */
    @JsonProperty("orders_amount")
    private Double ordersAmount;

    /**
     * 返回商品的价格.
     */
    @JsonProperty("returns_amount")
    private Double returnsAmount;

    /**
     * 子委员会对销售商品.
     */
    @JsonProperty("commission_amount")
    private Double commissionAmount;

    /**
     * 额外的服务.
     */
    @JsonProperty("services_amount")
    private Double servicesAmount;

    /**
     * 运营服务的总额.
     */
    @JsonProperty("item_delivery_and_return_amount")
    private Double itemDeliveryAndReturnAmount;

    /**
     * 汇率代码,该货币的代码是佣金.
     */
    @JsonProperty("currency_code")
    private String currencyCode;
}
