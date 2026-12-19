package io.github.syttz.ozon4j.core.api.performance.product.impl;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.performance.product.ExtcampaignAddProductsRequest;
import io.github.syttz.ozon4j.model.performance.product.ExtcampaignDeleteProductsRequest;
import io.github.syttz.ozon4j.model.performance.product.ExtcampaignGetProductsCompetitiveBidsResponse;
import io.github.syttz.ozon4j.model.performance.product.ExtcampaignGetProductsResponseV2;
import io.github.syttz.ozon4j.model.performance.product.ExtcampaignUpdateProductsRequest;
import io.github.syttz.ozon4j.core.api.performance.product.ProductApi;
import java.io.IOException;
import java.util.List;

/**
 * ProductApi 的默认实现（OkHttp 异步）
 */
public class ProductApiImpl implements ProductApi {

    private final OzonHttpClient httpClient;

    public ProductApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态）。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public OzonHttpClient.Empty addProducts(ExtcampaignAddProductsRequest request, String campaignId) throws OzonErrorException, IOException {
        return httpClient.post(io.github.syttz.ozon4j.core.http.UrlBuilder.path("/api/client/campaign/" + io.github.syttz.ozon4j.core.http.UrlBuilder.encode(campaignId) + "/products"), request, OzonHttpClient.Empty.class);
    }

    @Override
    public OzonHttpClient.Empty updateProducts(ExtcampaignUpdateProductsRequest request, String campaignId) throws OzonErrorException, IOException {
        return httpClient.post(io.github.syttz.ozon4j.core.http.UrlBuilder.path("/api/client/campaign/" + io.github.syttz.ozon4j.core.http.UrlBuilder.encode(campaignId) + "/products"), request, OzonHttpClient.Empty.class);
    }

    @Override
    public ExtcampaignGetProductsResponseV2 getProductsV2(String campaignId, Long page, Long pageSize) throws OzonErrorException, IOException {
        return httpClient.get(io.github.syttz.ozon4j.core.http.UrlBuilder.query("/api/client/campaign/" + io.github.syttz.ozon4j.core.http.UrlBuilder.encode(campaignId) + "/v2/products", "page", page, "pageSize", pageSize), io.github.syttz.ozon4j.model.performance.product.ExtcampaignGetProductsResponseV2.class);
    }

    @Override
    public OzonHttpClient.Empty deleteProducts(ExtcampaignDeleteProductsRequest request, String campaignId) throws OzonErrorException, IOException {
        return httpClient.post(io.github.syttz.ozon4j.core.http.UrlBuilder.path("/api/client/campaign/" + io.github.syttz.ozon4j.core.http.UrlBuilder.encode(campaignId) + "/products/delete"), request, OzonHttpClient.Empty.class);
    }

    @Override
    public ExtcampaignGetProductsCompetitiveBidsResponse getProductsCompetitiveBids(String campaignId, List<String> skus) throws OzonErrorException, IOException {
        return httpClient.get(io.github.syttz.ozon4j.core.http.UrlBuilder.query("/api/client/campaign/" + io.github.syttz.ozon4j.core.http.UrlBuilder.encode(campaignId) + "/products/bids/competitive", "skus", skus), io.github.syttz.ozon4j.model.performance.product.ExtcampaignGetProductsCompetitiveBidsResponse.class);
    }

}
