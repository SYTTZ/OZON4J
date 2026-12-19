package io.github.syttz.ozon4j.core.api.impl;

import io.github.syttz.ozon4j.core.api.PerformanceClient;
import io.github.syttz.ozon4j.core.api.performance.ad.AdApi;
import io.github.syttz.ozon4j.core.api.performance.ad.impl.AdApiImpl;
import io.github.syttz.ozon4j.core.api.performance.campaign.CampaignApi;
import io.github.syttz.ozon4j.core.api.performance.campaign.impl.CampaignApiImpl;
import io.github.syttz.ozon4j.core.api.performance.product.ProductApi;
import io.github.syttz.ozon4j.core.api.performance.product.impl.ProductApiImpl;
import io.github.syttz.ozon4j.core.api.performance.searchpromo.SearchPromoApi;
import io.github.syttz.ozon4j.core.api.performance.searchpromo.impl.SearchPromoApiImpl;
import io.github.syttz.ozon4j.core.api.performance.statistics.StatisticsApi;
import io.github.syttz.ozon4j.core.api.performance.statistics.impl.StatisticsApiImpl;
import io.github.syttz.ozon4j.core.api.performance.vendor.VendorApi;
import io.github.syttz.ozon4j.core.api.performance.vendor.impl.VendorApiImpl;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;

/**
 * PerformanceClient 子类型的默认实现：持有 6 个 Performance 领域 Service。
 *
 * <p>这些 Service 使用一个已按 Performance 配置的 {@link OzonHttpClient}
 * （baseUrl 为 Performance 地址、鉴权走动态 Bearer 令牌）。</p>
 */
public final class PerformanceClientImpl implements PerformanceClient {

    private final CampaignApi campaignApi;
    private final StatisticsApi statisticsApi;
    private final AdApi adApi;
    private final ProductApi productApi;
    private final SearchPromoApi searchPromoApi;
    private final VendorApi vendorApi;

    public PerformanceClientImpl(OzonHttpClient httpClient) {
        this.campaignApi = new CampaignApiImpl(httpClient);
        this.statisticsApi = new StatisticsApiImpl(httpClient);
        this.adApi = new AdApiImpl(httpClient);
        this.productApi = new ProductApiImpl(httpClient);
        this.searchPromoApi = new SearchPromoApiImpl(httpClient);
        this.vendorApi = new VendorApiImpl(httpClient);
    }

    @Override
    public CampaignApi campaignApi() {
        return campaignApi;
    }

    @Override
    public StatisticsApi statisticsApi() {
        return statisticsApi;
    }

    @Override
    public AdApi adApi() {
        return adApi;
    }

    @Override
    public ProductApi productApi() {
        return productApi;
    }

    @Override
    public SearchPromoApi searchPromoApi() {
        return searchPromoApi;
    }

    @Override
    public VendorApi vendorApi() {
        return vendorApi;
    }
}
