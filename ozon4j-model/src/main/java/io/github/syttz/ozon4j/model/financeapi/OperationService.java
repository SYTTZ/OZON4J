package io.github.syttz.ozon4j.model.financeapi;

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
public class OperationService {

    /**
     * 服务名称: - {@code MarketplaceNotDeliveredCostItem} 从买方返回未需的货物到仓库. - {@code MarketplaceReturnAfterDeliveryCostItem} 从买方返回到仓库后的货物. - {@code MarketplaceDeliveryCostItem} 到买方送货. - {@code MarketplaceSaleReviewsItem} 在平台上收购回复. - {@code ItemAdvertisementForSupplierLogistic} 将货物送到Ozon仓库. - {@code OperationMarketplaceServiceStorage} 货物放置. - {@code MarketplaceMarketingActionCostItem} 商品推广. - {@code MarketplaceServiceItemInstallment} 推广和销售分期. - {@code MarketplaceServiceItemMarkingItems} 商品的强制标记. - {@code MarketplaceServiceItemFlexiblePaymentSchedule} 灵活的支付时间表. - {@code MarketplaceServiceItemReturnFromStock} 装备出口的商品. - {@code ItemAdvertisementForSupplierLogisticSeller} 运输和探险服务. - {@code ItemAgentServiceStarsMembership} 服务报酬. - {@code MarketplaceServiceItemDropoffPVZ} 处理发货. - {@code MarketplaceServiceItemDropoffSC} 处理发货. - {@code MarketplaceServiceItemFulfillment} 订单组装. - {@code MarketplaceServiceItemPickup} 出口车辆到卖家的地址接收发货. - {@code MarketplaceServiceItemReturnAfterDelivToCustomer} 回归处理. - {@code MarketplaceServiceItemReturnFlowTrans} 回路. - {@code MarketplaceServiceItemReturnNotDelivToCustomer} 处理取消. - {@code MarketplaceServiceItemReturnPartGoodsCustomer} 处理不购买. - {@code MarketplaceRedistributionOfAcquiringOperation} 支付收购. - {@code MarketplaceReturnStorageServiceAtThePickupPointFbsItem} 短期放弃FBS. - {@code MarketplaceReturnStorageServiceInTheWarehouseFbsItem} 长期放弃FBS. - {@code MarketplaceServiceItemDeliveryKGT} 供货单大型商品 (KGT). - {@code MarketplaceServiceItemDirectFlowLogistic} 物流. - {@code MarketplaceServiceItemReturnFlowLogistic} 反转物流. - {@code MarketplaceServicePremiumCashbackIndividualPoints} 促销服务 卖家的奖金. - {@code MarketplaceServicePremiumPromotion} 促销服务 Premium,固定佣金. - {@code OperationMarketplaceWithHoldingForUndeliverableGoods} 持久不到期的商品.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 价格.
     */
    @JsonProperty("price")
    private Double price;
}
