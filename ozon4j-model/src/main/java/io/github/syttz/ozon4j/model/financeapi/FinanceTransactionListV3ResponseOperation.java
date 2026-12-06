package io.github.syttz.ozon4j.model.financeapi;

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
public class FinanceTransactionListV3ResponseOperation {

    /**
     * 商品价格,包括卖家的折扣.
     */
    @JsonProperty("accruals_for_sale")
    private Double accrualsForSale;

    /**
     * 总计是这个操作的总额.
     */
    @JsonProperty("amount")
    private Double amount;

    /**
     * 交付费用,用于2021年2月1日之前的关税,以及大型货物的关税.
     */
    @JsonProperty("delivery_charge")
    private Double deliveryCharge;

    /**
     * 商品信息.
     */
    @JsonProperty("items")
    private List<OperationItem> items;

    /**
     * 截止日期.
     */
    @JsonProperty("operation_date")
    private String operationDate;

    /**
     * 操作标识符.
     */
    @JsonProperty("operation_id")
    private Long operationId;

    /**
     * 这种情况.
     */
    @JsonProperty("operation_type")
    private String operationType;

    /**
     * 术语是什么?
     */
    @JsonProperty("operation_type_name")
    private String operationTypeName;

    @JsonProperty("posting")
    private OperationPosting posting;

    /**
     * 收回和取消到2021年2月1日之前有效的关税费,以及大型货物费.
     */
    @JsonProperty("return_delivery_charge")
    private Double returnDeliveryCharge;

    /**
     * 销售佣金或销售佣金退还.
     */
    @JsonProperty("sale_commission")
    private Double saleCommission;

    /**
     * 服务的名称.
     */
    @JsonProperty("services")
    private List<OperationService> services;

    /**
     * 计算类型: - {@code all} 所有, - {@code orders} 订单, - {@code returns} 退款和取消, - {@code services} 服务费, - {@code compensation} 补偿, - {@code transferDelivery} 运输成本, - {@code other} 等.
     */
    @JsonProperty("type")
    private String type;
}
