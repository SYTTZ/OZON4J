package io.github.syttz.ozon4j.model.financeapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 查询结果.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Financev3FinanceTransactionTotalsV3ResponseResult {

    /**
     * 商品和回归的总价值.
     */
    @JsonProperty("accruals_for_sale")
    private Double accrualsForSale;

    /**
     * 补偿.
     */
    @JsonProperty("compensation_amount")
    private Double compensationAmount;

    /**
     * 根据"卖家选择的交付"计划工作时的交付和返回费用.
     */
    @JsonProperty("money_transfer")
    private Double moneyTransfer;

    /**
     * 其他计算.
     */
    @JsonProperty("others_amount")
    private Double othersAmount;

    /**
     * 交付服务的成本是从2021年2月1日起,交付的新佣金和关税. 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付服务的成本是: 交付的成本是: 交付的成本是: 交付的成本是: 交付的成本是: 交付的成本是: 交付的成本是
     */
    @JsonProperty("processing_and_delivery")
    private Double processingAndDelivery;

    /**
     * 返回大道,回报处理,取消和不购买商品的成本,以及从2021年2月1日起引入新的佣金和关税之前的回报. 大道集团之间货物运输.最后一英里向购买者送货,通过邮寄或快递.
     */
    @JsonProperty("refunds_and_cancellations")
    private Double refundsAndCancellations;

    /**
     * 商品出售时扣留的佣金,返回时扣留的佣金.
     */
    @JsonProperty("sale_commission")
    private Double saleCommission;

    /**
     * 额外的服务的成本,与货物交付和返回直接无关.例如,推广或放置货物.
     */
    @JsonProperty("services_amount")
    private Double servicesAmount;
}
