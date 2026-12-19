package io.github.syttz.ozon4j.core.api.performance.campaign.impl;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.performance.campaign.ExtcampaignBidBySKURequest;
import io.github.syttz.ozon4j.model.performance.campaign.ExtcampaignBidBySKUResponse;
import io.github.syttz.ozon4j.model.performance.campaign.ExtcampaignCampaignObjectsList;
import io.github.syttz.ozon4j.model.performance.campaign.ExtcampaignCampaignsList;
import io.github.syttz.ozon4j.model.performance.campaign.ExtcampaignListLimitsResponse;
import io.github.syttz.ozon4j.model.performance.campaign.ExtcampaignListProductsWithBonusesResponse;
import io.github.syttz.ozon4j.core.api.performance.campaign.CampaignApi;
import java.io.IOException;
import java.util.List;

/**
 * CampaignApi 的默认实现（OkHttp 异步）
 */
public class CampaignApiImpl implements CampaignApi {

    private final OzonHttpClient httpClient;

    public CampaignApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态）。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public ExtcampaignCampaignsList listCampaigns(List<String> campaignIds, String advObjectType, String state, Long page, Long pageSize) throws OzonErrorException, IOException {
        return httpClient.get(io.github.syttz.ozon4j.core.http.UrlBuilder.query("/api/client/campaign", "campaignIds", campaignIds, "advObjectType", advObjectType, "state", state, "page", page, "pageSize", pageSize), io.github.syttz.ozon4j.model.performance.campaign.ExtcampaignCampaignsList.class);
    }

    @Override
    public ExtcampaignCampaignObjectsList listCampaignObjects(String campaignId) throws OzonErrorException, IOException {
        return httpClient.get(io.github.syttz.ozon4j.core.http.UrlBuilder.path("/api/client/campaign/" + io.github.syttz.ozon4j.core.http.UrlBuilder.encode(campaignId) + "/objects"), io.github.syttz.ozon4j.model.performance.campaign.ExtcampaignCampaignObjectsList.class);
    }

    @Override
    public ExtcampaignListLimitsResponse getLimitsList() throws OzonErrorException, IOException {
        return httpClient.get("/api/client/limits/list", io.github.syttz.ozon4j.model.performance.campaign.ExtcampaignListLimitsResponse.class);
    }

    @Override
    public ExtcampaignBidBySKUResponse bidBySKU(ExtcampaignBidBySKURequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.performance.campaign.ExtcampaignBidBySKUResponse.class).execute("/api/client/min/sku", request);
    }

    @Override
    public ExtcampaignListProductsWithBonusesResponse listProductsWithBonuses2() throws OzonErrorException, IOException {
        return httpClient.get("/api/client/products_with_bonuses", io.github.syttz.ozon4j.model.performance.campaign.ExtcampaignListProductsWithBonusesResponse.class);
    }

}
