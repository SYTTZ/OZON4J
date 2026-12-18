package io.github.syttz.ozon4j.performance.api.impl;

import io.github.syttz.ozon4j.core.config.OzonClientConfig;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.performance.api.OzonClient;
import io.github.syttz.ozon4j.performance.api.ad.AdApi;
import io.github.syttz.ozon4j.performance.api.ad.impl.AdApiImpl;
import io.github.syttz.ozon4j.performance.api.campaign.CampaignApi;
import io.github.syttz.ozon4j.performance.api.campaign.impl.CampaignApiImpl;
import io.github.syttz.ozon4j.performance.api.product.ProductApi;
import io.github.syttz.ozon4j.performance.api.product.impl.ProductApiImpl;
import io.github.syttz.ozon4j.performance.api.searchpromo.SearchPromoApi;
import io.github.syttz.ozon4j.performance.api.searchpromo.impl.SearchPromoApiImpl;
import io.github.syttz.ozon4j.performance.api.statistics.StatisticsApi;
import io.github.syttz.ozon4j.performance.api.statistics.impl.StatisticsApiImpl;
import io.github.syttz.ozon4j.performance.api.vendor.VendorApi;
import io.github.syttz.ozon4j.performance.api.vendor.impl.VendorApiImpl;
import java.io.IOException;

/**
 * OzonClient 的默认实现：OkHttp 异步 + Result 返回，失败不抛异常。
 */
public class OzonClientImpl implements OzonClient {

    private final OzonHttpClient executor;
    private final CampaignApi campaignApi;
    private final StatisticsApi statisticsApi;
    private final AdApi adApi;
    private final ProductApi productApi;
    private final SearchPromoApi searchPromoApi;
    private final VendorApi vendorApi;

    public OzonClientImpl(OzonClientConfig config) {
        this(OzonHttpClients.create(config));
    }

    /** 直接传入自定义实现（自定义代理/连接池/SSLContext 时使用）。 */
    public OzonClientImpl(io.github.syttz.ozon4j.core.http.OzonHttpClient executor) {
        this.executor = executor;
        this.campaignApi = new CampaignApiImpl(executor);
        this.statisticsApi = new StatisticsApiImpl(executor);
        this.adApi = new AdApiImpl(executor);
        this.productApi = new ProductApiImpl(executor);
        this.searchPromoApi = new SearchPromoApiImpl(executor);
        this.vendorApi = new VendorApiImpl(executor);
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

    // ------------------------------------------------------------------ 通用兜底

    @Override
    public <T> T post(String path, Object body, Class<T> responseType) throws OzonErrorException {
        return executor.post(path, body, responseType);
    }

    @Override
    public OzonHttpClient.Empty post(String path, Object body) throws OzonErrorException {
        return executor.post(path, body);
    }

    @Override
    public String postRaw(String path, Object body) throws OzonErrorException {
        return executor.postRaw(path, body);
    }

    @Override
    public void setMaxRetryTimes(int maxRetryTimes) {
        executor.setMaxRetryTimes(maxRetryTimes);
    }

    @Override
    public void setRetrySleepMillis(long retrySleepMillis) {
        executor.setRetrySleepMillis(retrySleepMillis);
    }

    @Override
    public io.github.syttz.ozon4j.core.http.HttpClientKind getHttpClientKind() {
        return executor.kind();
    }

    @Override
    public void close() {
        executor.close();
    }
}
