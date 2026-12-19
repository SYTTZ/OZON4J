package io.github.syttz.ozon4j.core.api;

import io.github.syttz.ozon4j.core.api.performance.ad.AdApi;
import io.github.syttz.ozon4j.core.api.performance.campaign.CampaignApi;
import io.github.syttz.ozon4j.core.api.performance.product.ProductApi;
import io.github.syttz.ozon4j.core.api.performance.searchpromo.SearchPromoApi;
import io.github.syttz.ozon4j.core.api.performance.statistics.StatisticsApi;
import io.github.syttz.ozon4j.core.api.performance.vendor.VendorApi;

/**
 * Ozon Performance API（营销/广告）子类型：6 个领域 Service。
 *
 * <p>通过 {@link OzonClient#performance()} 获取。</p>
 *
 * <pre>
 * OzonClient client = ...;  // 已配置 Performance 凭据
 * client.performance().campaignApi().listCampaigns(null, null, null, 1L, 20L);
 * </pre>
 */
public interface PerformanceClient {

    /** 广告活动（Campaign）。 */
    CampaignApi campaignApi();

    /** 统计报表（Statistics）。 */
    StatisticsApi statisticsApi();

    /** 广告位与创意（Ad）。 */
    AdApi adApi();

    /** 推广商品与竞价（Product）。 */
    ProductApi productApi();

    /** 搜索推广（Search-Promo）。 */
    SearchPromoApi searchPromoApi();

    /** 供应商统计（Vendor）。 */
    VendorApi vendorApi();
}
