package io.github.syttz.ozon4j.core.api.pricingstrategy.impl;

import io.github.syttz.ozon4j.core.api.pricingstrategy.PricingStrategyAPIApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.pricingstrategy.V1AddStrategyItemsRequest;
import io.github.syttz.ozon4j.model.pricingstrategy.V1AddStrategyItemsResponse;
import io.github.syttz.ozon4j.model.pricingstrategy.V1CreatePricingStrategyRequest;
import io.github.syttz.ozon4j.model.pricingstrategy.V1CreatePricingStrategyResponse;
import io.github.syttz.ozon4j.model.pricingstrategy.V1DeleteStrategyItemsResponse;
import io.github.syttz.ozon4j.model.pricingstrategy.V1Empty;
import io.github.syttz.ozon4j.model.pricingstrategy.V1GetCompetitorsRequest;
import io.github.syttz.ozon4j.model.pricingstrategy.V1GetCompetitorsResponse;
import io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyIDsByItemIDsResponse;
import io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyItemInfoRequest;
import io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyItemInfoResponse;
import io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyItemsResponse;
import io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyListRequest;
import io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyListResponse;
import io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyResponse;
import io.github.syttz.ozon4j.model.pricingstrategy.V1ItemIDsRequest;
import io.github.syttz.ozon4j.model.pricingstrategy.V1StrategyRequest;
import io.github.syttz.ozon4j.model.pricingstrategy.V1UpdatePricingStrategyRequest;
import io.github.syttz.ozon4j.model.pricingstrategy.V1UpdateStatusStrategyRequest;
import java.io.IOException;

/**
 * PricingStrategyAPIApi 的默认实现（OkHttp 异步）
 */
public class PricingStrategyAPIApiImpl implements PricingStrategyAPIApi {

    private final OzonHttpClient httpClient;

    public PricingStrategyAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1GetCompetitorsResponse competitors(V1GetCompetitorsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.pricingstrategy.V1GetCompetitorsResponse.class).execute("/v1/pricing-strategy/competitors/list", request);
    }

    @Override
    public V1GetStrategyListResponse list(V1GetStrategyListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyListResponse.class).execute("/v1/pricing-strategy/list", request);
    }

    @Override
    public V1CreatePricingStrategyResponse create(V1CreatePricingStrategyRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.pricingstrategy.V1CreatePricingStrategyResponse.class).execute("/v1/pricing-strategy/create", request);
    }

    @Override
    public V1GetStrategyResponse info(V1StrategyRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyResponse.class).execute("/v1/pricing-strategy/info", request);
    }

    @Override
    public V1Empty update(V1UpdatePricingStrategyRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.pricingstrategy.V1Empty.class).execute("/v1/pricing-strategy/update", request);
    }

    @Override
    public V1AddStrategyItemsResponse itemsAdd(V1AddStrategyItemsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.pricingstrategy.V1AddStrategyItemsResponse.class).execute("/v1/pricing-strategy/products/add", request);
    }

    @Override
    public V1GetStrategyIDsByItemIDsResponse ids(V1ItemIDsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyIDsByItemIDsResponse.class).execute("/v1/pricing-strategy/strategy-ids-by-product-ids", request);
    }

    @Override
    public V1GetStrategyItemsResponse itemsList(V1StrategyRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyItemsResponse.class).execute("/v1/pricing-strategy/products/list", request);
    }

    @Override
    public V1GetStrategyItemInfoResponse itemsInfo(V1GetStrategyItemInfoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.pricingstrategy.V1GetStrategyItemInfoResponse.class).execute("/v1/pricing-strategy/product/info", request);
    }

    @Override
    public V1DeleteStrategyItemsResponse itemsDelete(V1ItemIDsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.pricingstrategy.V1DeleteStrategyItemsResponse.class).execute("/v1/pricing-strategy/products/delete", request);
    }

    @Override
    public V1Empty status(V1UpdateStatusStrategyRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.pricingstrategy.V1Empty.class).execute("/v1/pricing-strategy/status", request);
    }

    @Override
    public V1Empty delete(V1StrategyRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.pricingstrategy.V1Empty.class).execute("/v1/pricing-strategy/delete", request);
    }

}
