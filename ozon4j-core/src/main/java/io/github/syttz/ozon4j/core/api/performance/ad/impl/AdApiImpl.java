package io.github.syttz.ozon4j.core.api.performance.ad.impl;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.performance.ad.Empty;
import io.github.syttz.ozon4j.model.performance.ad.ExtcampaignCalculateDynamicBudgetRequest;
import io.github.syttz.ozon4j.model.performance.ad.ExtcampaignCalculateDynamicBudgetResponse;
import io.github.syttz.ozon4j.model.performance.ad.ExtcampaignCampaign;
import io.github.syttz.ozon4j.model.performance.ad.ExtcampaignCampaignID;
import io.github.syttz.ozon4j.model.performance.ad.ExtcampaignCreateProductCampaignRequestV2CPC;
import io.github.syttz.ozon4j.model.performance.ad.ExtcampaignPatchProductCampaignRequest;
import io.github.syttz.ozon4j.core.api.performance.ad.AdApi;
import java.io.IOException;

/**
 * AdApi 的默认实现（OkHttp 异步）
 */
public class AdApiImpl implements AdApi {

    private final OzonHttpClient httpClient;

    public AdApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态）。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public ExtcampaignCampaignID createProductCampaignCPCV2(ExtcampaignCreateProductCampaignRequestV2CPC request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.performance.ad.ExtcampaignCampaignID.class).execute("/api/client/campaign/cpc/v2/product", request);
    }

    @Override
    public ExtcampaignCalculateDynamicBudgetResponse calculateDynamicBudget(ExtcampaignCalculateDynamicBudgetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.performance.ad.ExtcampaignCalculateDynamicBudgetResponse.class).execute("/external/api/dynamic_budget", request);
    }

    @Override
    public ExtcampaignCampaign activateCampaign(Empty request, String campaignId) throws OzonErrorException, IOException {
        return httpClient.post(io.github.syttz.ozon4j.core.http.UrlBuilder.path("/api/client/campaign/" + io.github.syttz.ozon4j.core.http.UrlBuilder.encode(campaignId) + "/activate"), request, io.github.syttz.ozon4j.model.performance.ad.ExtcampaignCampaign.class);
    }

    @Override
    public ExtcampaignCampaign deactivateCampaign(Empty request, String campaignId) throws OzonErrorException, IOException {
        return httpClient.post(io.github.syttz.ozon4j.core.http.UrlBuilder.path("/api/client/campaign/" + io.github.syttz.ozon4j.core.http.UrlBuilder.encode(campaignId) + "/deactivate"), request, io.github.syttz.ozon4j.model.performance.ad.ExtcampaignCampaign.class);
    }

    @Override
    public ExtcampaignCampaignID patchProductCampaign(ExtcampaignPatchProductCampaignRequest request, String campaignId) throws OzonErrorException, IOException {
        return httpClient.post(io.github.syttz.ozon4j.core.http.UrlBuilder.path("/api/client/campaign/" + io.github.syttz.ozon4j.core.http.UrlBuilder.encode(campaignId) + ""), request, io.github.syttz.ozon4j.model.performance.ad.ExtcampaignCampaignID.class);
    }

}
