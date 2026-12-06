package io.github.syttz.ozon4j.model.reportapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 详细说明.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class FinanceCashFlowStatementListResponseService {

    /**
     * 操作名称: - {@code MarketplaceServiceItemElectronicServiceStencil} 服务  交通; - {@code MarketplaceServiceItemElectronicServicesPromotionInSearch} 服务  搜索中的移动; - {@code MarketplaceServiceItemElectronicServicesBrandShelf}  品牌服务 ; - {@code MarketplaceServiceBrandPromotion}和 {@code MarketplaceServiceBrandCommission} 服务 品牌的移动; - {@code MarketplaceServiceItemMarketingServices}  营销服务; - {@code MarketplaceServiceItemTechnicalServicesAndOtherServices}  技术和其他服务; - {@code MarketplaceServiceItemOtherElectronicServices}  其他电子服务; - {@code ItemAgentServiceStarsMembership} 星级商品; - {@code MarketplaceReturnStorageServiceAtThePickupPointFbsItem} 短期放弃FBS回报; - {@code MarketplaceSaleReviewsItem} 平台上收购回复; - {@code MarketplaceServicePremiumCashbackIndividualPoints} 促销服务 卖家的奖金; - {@code OperationMarketplaceServiceStorage} 货物放弃服务; - {@code MarketplaceServiceStockDisposal} 废弃流动; - {@code MarketplaceReturnDisposalServiceFbsItem} 废弃FBS; - {@code MarketplaceServiceItemFlexiblePaymentSchedule} 服务  灵活支付时间表; - {@code MarketplaceServiceProcessingSpoilage}  处理婚姻; - {@code MarketplaceServiceProcessingIdentifiedSurplus} 处理已识别的剩余; - {@code MarketplaceServiceProcessingIdentifiedDiscrepancies} 预订仓库的位置; - {@code MarketplaceServiceItemInternetSiteAdvertising}  Ozon网站上的广告; - {@code MarketplaceServiceItemSubscribtionPremium}  优惠签名; - {@code MarketplaceAgencyFeeAggregator3PLGlobalItem}  Ozon代理奖励.
     */
    @JsonProperty("name")
    private String name;

    /**
     * 按手术费用.
     */
    @JsonProperty("price")
    private Double price;
}
