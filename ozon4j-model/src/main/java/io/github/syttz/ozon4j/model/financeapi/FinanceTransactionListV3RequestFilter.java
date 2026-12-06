package io.github.syttz.ozon4j.model.financeapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 光器.
 *
 * 以下字段组至少提供一组：`posting_number`；`date`。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class FinanceTransactionListV3RequestFilter {

    @JsonProperty("date")
    private FilterPeriod date;

    /**
     * 交易类型: - {@code ClientReturnAgentOperation} 收回,取消,不购买从买方; - {@code MarketplaceMarketingActionCostOperation} 商品推广服务; - {@code MarketplaceSaleReviewsOperation} 在平台上购买回复; - {@code MarketplaceSellerCompensationOperation} 其他补偿; - {@code OperationAgentDeliveredToCustomer} 向买方交付; - {@code OperationAgentDeliveredToCustomerCanceled} 向买方交付 正确的计费; - {@code OperationAgentStornoDeliveredToCustomer} 向买方交付 取消计费; - {@code OperationClaim}  根据索赔的计算; - {@code OperationCorrectionSeller}  相互计算的库存; - {@code OperationDefectiveWriteOff}  对于仓库中损坏的货物的赔偿; - {@code OperationItemReturn}  送货和回归,取消,不购买的处理; - {@code OperationLackWriteOff}  对于仓库中丢失的货物的赔偿; - {@code OperationMarketplaceCrossDockServiceWriteOff}  货物到 Ozon 仓库 (跨道金); - {@code OperationMarketplaceServiceStorage}  货物在仓库中放置服务; - {@code OperationSetOff} 与其他对手的合同进行互约; - {@code MarketplaceSellerReexposureDeliveryReturnOperation} 从买方发送的转账; - {@code OperationReturnGoodsFBSofRMS} 送货和回报处理,取消,不购买; - {@code ReturnAgentOperationRFBS} 送货的转账回报; - {@code ItemAgentServiceStarsMembership} 服务报酬 [星品]https://s.ozon.ru/e7NlR6b); - {@code MarketplaceSellerShippingCompensationReturnOperation} 送货的转账赔偿; - {@code OperationMarketplaceServicePremiumCashback}  优惠服务; - {@code MarketplaceServicePremiumPromotion}  优惠服务,固定佣金; - {@code MarketplaceRedistributionOfAcquiringOperation}  收购支付; - {@code MarketplaceReturnStorageServiceAtThePickupPointFbsItem}  短期放弃FBS回报; - {@code MarketplaceReturnStorageServiceInTheWarehouseFbsItem}  长期放弃FBS回报; - {@code MarketplaceServiceItemDeliveryKGT}  送货KGT; - {@code MarketplaceServiceItemDirectFlowLogistic}  运输; - {@code MarketplaceServiceItemReturnFlowLogistic}  逆运输; - {@code MarketplaceServicePremiumCashbackIndividualPoints}  促销服务  卖家奖金; - {@code OperationMarketplaceWithHoldingForUndeliverableGoods}
     */
    @JsonProperty("operation_type")
    private List<String> operationType;

    /**
     * 发货单号.
     */
    @JsonProperty("posting_number")
    private String postingNumber;

    /**
     * 计算类型: - {@code all} 所有, - {@code orders} 订单, - {@code returns} 退款和取消, - {@code services} 服务费, - {@code compensation} 补偿, - {@code transferDelivery} 运输成本, - {@code other} 等. 例如,收回货物时,收回货物的价值被扣除,收回佣金,收回货物后收回服务.
     */
    @JsonProperty("transaction_type")
    private String transactionType;
}
