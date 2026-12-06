package io.github.syttz.ozon4j.core.api.analyticsapi.impl;

import io.github.syttz.ozon4j.core.api.analyticsapi.AnalyticsAPIApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.analyticsapi.AnalyticsStockOnWarehouseRequest;
import io.github.syttz.ozon4j.model.analyticsapi.AnalyticsStockOnWarehouseResponse;
import io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsStocksRequest;
import io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsStocksResponse;
import io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsTurnoverStocksRequest;
import io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsTurnoverStocksResponse;
import java.io.IOException;

/**
 * AnalyticsAPIApi 的默认实现（OkHttp 异步）
 */
public class AnalyticsAPIApiImpl implements AnalyticsAPIApi {

    private final OzonHttpClient httpClient;

    public AnalyticsAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public AnalyticsStockOnWarehouseResponse analyticsGetStockOnWarehousesV2(AnalyticsStockOnWarehouseRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.analyticsapi.AnalyticsStockOnWarehouseResponse.class).execute("/v2/analytics/stock_on_warehouses", request);
    }

    @Override
    public V1AnalyticsTurnoverStocksResponse stocksTurnover(V1AnalyticsTurnoverStocksRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsTurnoverStocksResponse.class).execute("/v1/analytics/turnover/stocks", request);
    }

    @Override
    public V1AnalyticsStocksResponse analyticsStocks(V1AnalyticsStocksRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsStocksResponse.class).execute("/v1/analytics/stocks", request);
    }

}
