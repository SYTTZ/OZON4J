package io.github.syttz.ozon4j.core.api.performance.searchpromo.impl;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignActivateAllSkuPromoCampaignResponse;
import io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignBatchDisableCarrotsRequest;
import io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignBatchDisableCarrotsResponse;
import io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignBatchDisableProductsRequest;
import io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignBatchEnableCarrotsRequest;
import io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignBatchEnableCarrotsResponse;
import io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignBatchEnableProductsRequest;
import io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignBatchEnableProductsResponseextcampaignBatchEnableProductsResponse;
import io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignDeleteSearchPromoBidsRequestV2;
import io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignGetCPOMinBidsResponse;
import io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignGetProductsRecommendedBidsRequest;
import io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignGetProductsRecommendedBidsResponse;
import io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignListSearchPromoProductsRequestV2;
import io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignListSearchPromoProductsResponseV2;
import io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignSetSearchPromoBidsRequestV2;
import io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignSetSearchPromoBidsResponseV2extcampaignSetSearchPromoBidsResponseV2;
import io.github.syttz.ozon4j.core.api.performance.searchpromo.SearchPromoApi;
import java.io.IOException;

/**
 * SearchPromoApi 的默认实现（OkHttp 异步）
 */
public class SearchPromoApiImpl implements SearchPromoApi {

    private final OzonHttpClient httpClient;

    public SearchPromoApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态）。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public ExtcampaignListSearchPromoProductsResponseV2 listSearchPromoProductsV2(ExtcampaignListSearchPromoProductsRequestV2 request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignListSearchPromoProductsResponseV2.class).execute("/api/client/campaign/search_promo/v2/products", request);
    }

    @Override
    public ExtcampaignGetProductsRecommendedBidsResponse getProductsRecommendedBids(ExtcampaignGetProductsRecommendedBidsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignGetProductsRecommendedBidsResponse.class).execute("/api/client/search_promo/bids/recommendation", request);
    }

    @Override
    public ExtcampaignSetSearchPromoBidsResponseV2extcampaignSetSearchPromoBidsResponseV2 setSearchPromoBidsV2(ExtcampaignSetSearchPromoBidsRequestV2 request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignSetSearchPromoBidsResponseV2extcampaignSetSearchPromoBidsResponseV2.class).execute("/api/client/campaign/search_promo/v2/bids/set", request);
    }

    @Override
    public ExtcampaignGetCPOMinBidsResponse getCPOMinBids(ExtcampaignGetProductsRecommendedBidsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignGetCPOMinBidsResponse.class).execute("/api/client/search_promo/get_cpo_min_bids", request);
    }

    @Override
    public ExtcampaignBatchEnableProductsResponseextcampaignBatchEnableProductsResponse batchEnableProducts(ExtcampaignBatchEnableProductsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignBatchEnableProductsResponseextcampaignBatchEnableProductsResponse.class).execute("/api/client/search_promo/product/enable", request);
    }

    @Override
    public OzonHttpClient.Empty batchDisableProducts(ExtcampaignBatchDisableProductsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/api/client/search_promo/product/disable", request);
    }

    @Override
    public OzonHttpClient.Empty deleteSearchPromoBidsV2(ExtcampaignDeleteSearchPromoBidsRequestV2 request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/api/client/campaign/search_promo/v2/bids/delete", request);
    }

    @Override
    public ExtcampaignActivateAllSkuPromoCampaignResponse activateAllSkuPromoCampaign() throws OzonErrorException, IOException {
        return httpClient.get("/api/client/campaign/all_sku_promo/activate", io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignActivateAllSkuPromoCampaignResponse.class);
    }

    @Override
    public OzonHttpClient.Empty deactivateAllSkuPromoCampaign() throws OzonErrorException, IOException {
        return httpClient.get("/api/client/campaign/all_sku_promo/deactivate", OzonHttpClient.Empty.class);
    }

    @Override
    public OzonHttpClient.Empty setAllSkuPromoCampaignBid2(String bid) throws OzonErrorException, IOException {
        return httpClient.get(io.github.syttz.ozon4j.core.http.UrlBuilder.query("/api/client/campaign/all_sku_promo/set_bid", "bid", bid), OzonHttpClient.Empty.class);
    }

    @Override
    public ExtcampaignBatchEnableCarrotsResponse batchEnableCarrots4(ExtcampaignBatchEnableCarrotsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignBatchEnableCarrotsResponse.class).execute("/api/client/campaign/search_promo/carrots/enable", request);
    }

    @Override
    public ExtcampaignBatchDisableCarrotsResponse batchDisableCarrots4(ExtcampaignBatchDisableCarrotsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.performance.searchpromo.ExtcampaignBatchDisableCarrotsResponse.class).execute("/api/client/campaign/search_promo/carrots/disable", request);
    }

}
