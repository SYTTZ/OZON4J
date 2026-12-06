package io.github.syttz.ozon4j.core.api.pricesstocks;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.pricesstocks.ProductImportProductsPricesRequest;
import io.github.syttz.ozon4j.model.pricesstocks.ProductImportProductsPricesResponse;
import io.github.syttz.ozon4j.model.pricesstocks.Productsv1GetProductInfoStocksByWarehouseFbsRequest;
import io.github.syttz.ozon4j.model.pricesstocks.Productsv1GetProductInfoStocksByWarehouseFbsResponse;
import io.github.syttz.ozon4j.model.pricesstocks.Productv1GetProductInfoStocksByWarehouseFboRequest;
import io.github.syttz.ozon4j.model.pricesstocks.Productv1GetProductInfoStocksByWarehouseFboResponse;
import io.github.syttz.ozon4j.model.pricesstocks.Productv2ProductsStocksRequest;
import io.github.syttz.ozon4j.model.pricesstocks.Productv2ProductsStocksResponse;
import io.github.syttz.ozon4j.model.pricesstocks.Productv5GetProductInfoPricesV5Request;
import io.github.syttz.ozon4j.model.pricesstocks.Productv5GetProductInfoPricesV5Response;
import io.github.syttz.ozon4j.model.pricesstocks.V1GetProductInfoDiscountedRequest;
import io.github.syttz.ozon4j.model.pricesstocks.V1GetProductInfoDiscountedResponse;
import io.github.syttz.ozon4j.model.pricesstocks.V1ProductActionTimerStatusRequest;
import io.github.syttz.ozon4j.model.pricesstocks.V1ProductActionTimerStatusResponse;
import io.github.syttz.ozon4j.model.pricesstocks.V1ProductActionTimerUpdateRequest;
import io.github.syttz.ozon4j.model.pricesstocks.V1ProductInfoWarehouseStocksRequest;
import io.github.syttz.ozon4j.model.pricesstocks.V1ProductInfoWarehouseStocksResponse;
import io.github.syttz.ozon4j.model.pricesstocks.V1ProductUpdateDiscountRequest;
import io.github.syttz.ozon4j.model.pricesstocks.V1ProductUpdateDiscountResponse;
import io.github.syttz.ozon4j.model.pricesstocks.V2GetProductInfoStocksByWarehouseFbsRequestV2;
import io.github.syttz.ozon4j.model.pricesstocks.V2GetProductInfoStocksByWarehouseFbsResponseV2;
import io.github.syttz.ozon4j.model.pricesstocks.V4GetProductInfoStocksRequest;
import io.github.syttz.ozon4j.model.pricesstocks.V4GetProductInfoStocksResponse;
import java.io.IOException;

/**
 * Prices&amp;StocksAPI 相关接口（由 paths 生成）
 *
 * 共 12 个同步方法，失败抛 OzonErrorException。
 */
public interface PricesStocksAPIApi {

    /**
     * Обновить количество товаров на складах
     *
     * POST /v2/products/stocks
     */
    Productv2ProductsStocksResponse productsStocksV2(Productv2ProductsStocksRequest request) throws OzonErrorException, IOException;

    /**
     * Информация о количестве товаров
     *
     * POST /v4/product/info/stocks
     */
    V4GetProductInfoStocksResponse getProductInfoStocks(V4GetProductInfoStocksRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию об остатках на складах FBO
     *
     * POST /v1/product/info/stocks-by-warehouse/fbo
     */
    Productv1GetProductInfoStocksByWarehouseFboResponse getProductInfoStocksByWarehouseFbo(Productv1GetProductInfoStocksByWarehouseFboRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию по остаткам на складе FBS и rFBS
     *
     * POST /v1/product/info/warehouse/stocks
     */
    V1ProductInfoWarehouseStocksResponse productInfoWarehouseStocks(V1ProductInfoWarehouseStocksRequest request) throws OzonErrorException, IOException;

    /**
     * Информация об остатках на складах продавца (FBS и rFBS)
     *
     * POST /v1/product/info/stocks-by-warehouse/fbs
     */
    Productsv1GetProductInfoStocksByWarehouseFbsResponse productStocksByWarehouseFbs(Productsv1GetProductInfoStocksByWarehouseFbsRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию об остатках на складах продавца
     *
     * POST /v2/product/info/stocks-by-warehouse/fbs
     */
    V2GetProductInfoStocksByWarehouseFbsResponseV2 getProductInfoStocksByWarehouseFbsV2(V2GetProductInfoStocksByWarehouseFbsRequestV2 request) throws OzonErrorException, IOException;

    /**
     * Обновить цену
     *
     * POST /v1/product/import/prices
     */
    ProductImportProductsPricesResponse importProductsPrices(ProductImportProductsPricesRequest request) throws OzonErrorException, IOException;

    /**
     * Обновление таймера актуальности минимальной цены
     *
     * POST /v1/product/action/timer/update
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty actionTimerUpdate(V1ProductActionTimerUpdateRequest request) throws OzonErrorException, IOException;

    /**
     * Получить статус установленного таймера
     *
     * POST /v1/product/action/timer/status
     */
    V1ProductActionTimerStatusResponse actionTimerStatus(V1ProductActionTimerStatusRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о цене товара
     *
     * POST /v5/product/info/prices
     */
    Productv5GetProductInfoPricesV5Response getProductInfoPrices(Productv5GetProductInfoPricesV5Request request) throws OzonErrorException, IOException;

    /**
     * Узнать информацию об уценке и основном товаре по SKU уценённого товара
     *
     * POST /v1/product/info/discounted
     */
    V1GetProductInfoDiscountedResponse getProductInfoDiscounted(V1GetProductInfoDiscountedRequest request) throws OzonErrorException, IOException;

    /**
     * Установить скидку на уценённый товар
     *
     * POST /v1/product/update/discount
     */
    V1ProductUpdateDiscountResponse productUpdateDiscount(V1ProductUpdateDiscountRequest request) throws OzonErrorException, IOException;

}
