package io.github.syttz.ozon4j.core.api.analyticsapi;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.analyticsapi.AnalyticsStockOnWarehouseRequest;
import io.github.syttz.ozon4j.model.analyticsapi.AnalyticsStockOnWarehouseResponse;
import io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsStocksRequest;
import io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsStocksResponse;
import io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsTurnoverStocksRequest;
import io.github.syttz.ozon4j.model.analyticsapi.V1AnalyticsTurnoverStocksResponse;
import java.io.IOException;

/**
 * AnalyticsAPI 相关接口（由 paths 生成）
 *
 * 共 3 个同步方法，失败抛 OzonErrorException。
 */
public interface AnalyticsAPIApi {

    /**
     * Отчёт по остаткам и товарам
     *
     * POST /v2/analytics/stock_on_warehouses
     */
    AnalyticsStockOnWarehouseResponse analyticsGetStockOnWarehousesV2(AnalyticsStockOnWarehouseRequest request) throws OzonErrorException, IOException;

    /**
     * Оборачиваемость товара
     *
     * POST /v1/analytics/turnover/stocks
     */
    V1AnalyticsTurnoverStocksResponse stocksTurnover(V1AnalyticsTurnoverStocksRequest request) throws OzonErrorException, IOException;

    /**
     * Получить аналитику по остаткам
     *
     * POST /v1/analytics/stocks
     */
    V1AnalyticsStocksResponse analyticsStocks(V1AnalyticsStocksRequest request) throws OzonErrorException, IOException;

}
