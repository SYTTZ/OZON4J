package com.syt.ozon4j.core.api.pricesstocks.impl;

import com.syt.ozon4j.core.api.pricesstocks.PricesStocksAPIApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.pricesstocks.ProductImportProductsPricesRequest;
import com.syt.ozon4j.model.pricesstocks.ProductImportProductsPricesResponse;
import com.syt.ozon4j.model.pricesstocks.Productsv1GetProductInfoStocksByWarehouseFbsRequest;
import com.syt.ozon4j.model.pricesstocks.Productsv1GetProductInfoStocksByWarehouseFbsResponse;
import com.syt.ozon4j.model.pricesstocks.Productv1GetProductInfoStocksByWarehouseFboRequest;
import com.syt.ozon4j.model.pricesstocks.Productv1GetProductInfoStocksByWarehouseFboResponse;
import com.syt.ozon4j.model.pricesstocks.Productv2ProductsStocksRequest;
import com.syt.ozon4j.model.pricesstocks.Productv2ProductsStocksResponse;
import com.syt.ozon4j.model.pricesstocks.Productv5GetProductInfoPricesV5Request;
import com.syt.ozon4j.model.pricesstocks.Productv5GetProductInfoPricesV5Response;
import com.syt.ozon4j.model.pricesstocks.V1GetProductInfoDiscountedRequest;
import com.syt.ozon4j.model.pricesstocks.V1GetProductInfoDiscountedResponse;
import com.syt.ozon4j.model.pricesstocks.V1ProductActionTimerStatusRequest;
import com.syt.ozon4j.model.pricesstocks.V1ProductActionTimerStatusResponse;
import com.syt.ozon4j.model.pricesstocks.V1ProductActionTimerUpdateRequest;
import com.syt.ozon4j.model.pricesstocks.V1ProductInfoWarehouseStocksRequest;
import com.syt.ozon4j.model.pricesstocks.V1ProductInfoWarehouseStocksResponse;
import com.syt.ozon4j.model.pricesstocks.V1ProductUpdateDiscountRequest;
import com.syt.ozon4j.model.pricesstocks.V1ProductUpdateDiscountResponse;
import com.syt.ozon4j.model.pricesstocks.V2GetProductInfoStocksByWarehouseFbsRequestV2;
import com.syt.ozon4j.model.pricesstocks.V2GetProductInfoStocksByWarehouseFbsResponseV2;
import com.syt.ozon4j.model.pricesstocks.V4GetProductInfoStocksRequest;
import com.syt.ozon4j.model.pricesstocks.V4GetProductInfoStocksResponse;
import java.io.IOException;

/**
 * PricesStocksAPIApi 的默认实现（OkHttp 异步）
 */
public class PricesStocksAPIApiImpl implements PricesStocksAPIApi {

    private final OzonHttpClient httpClient;

    public PricesStocksAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public Productv2ProductsStocksResponse productsStocksV2(Productv2ProductsStocksRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.pricesstocks.Productv2ProductsStocksResponse.class).execute("/v2/products/stocks", request);
    }

    @Override
    public V4GetProductInfoStocksResponse getProductInfoStocks(V4GetProductInfoStocksRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.pricesstocks.V4GetProductInfoStocksResponse.class).execute("/v4/product/info/stocks", request);
    }

    @Override
    public Productv1GetProductInfoStocksByWarehouseFboResponse getProductInfoStocksByWarehouseFbo(Productv1GetProductInfoStocksByWarehouseFboRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.pricesstocks.Productv1GetProductInfoStocksByWarehouseFboResponse.class).execute("/v1/product/info/stocks-by-warehouse/fbo", request);
    }

    @Override
    public V1ProductInfoWarehouseStocksResponse productInfoWarehouseStocks(V1ProductInfoWarehouseStocksRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.pricesstocks.V1ProductInfoWarehouseStocksResponse.class).execute("/v1/product/info/warehouse/stocks", request);
    }

    @Override
    public Productsv1GetProductInfoStocksByWarehouseFbsResponse productStocksByWarehouseFbs(Productsv1GetProductInfoStocksByWarehouseFbsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.pricesstocks.Productsv1GetProductInfoStocksByWarehouseFbsResponse.class).execute("/v1/product/info/stocks-by-warehouse/fbs", request);
    }

    @Override
    public V2GetProductInfoStocksByWarehouseFbsResponseV2 getProductInfoStocksByWarehouseFbsV2(V2GetProductInfoStocksByWarehouseFbsRequestV2 request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.pricesstocks.V2GetProductInfoStocksByWarehouseFbsResponseV2.class).execute("/v2/product/info/stocks-by-warehouse/fbs", request);
    }

    @Override
    public ProductImportProductsPricesResponse importProductsPrices(ProductImportProductsPricesRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.pricesstocks.ProductImportProductsPricesResponse.class).execute("/v1/product/import/prices", request);
    }

    @Override
    public OzonHttpClient.Empty actionTimerUpdate(V1ProductActionTimerUpdateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/product/action/timer/update", request);
    }

    @Override
    public V1ProductActionTimerStatusResponse actionTimerStatus(V1ProductActionTimerStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.pricesstocks.V1ProductActionTimerStatusResponse.class).execute("/v1/product/action/timer/status", request);
    }

    @Override
    public Productv5GetProductInfoPricesV5Response getProductInfoPrices(Productv5GetProductInfoPricesV5Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.pricesstocks.Productv5GetProductInfoPricesV5Response.class).execute("/v5/product/info/prices", request);
    }

    @Override
    public V1GetProductInfoDiscountedResponse getProductInfoDiscounted(V1GetProductInfoDiscountedRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.pricesstocks.V1GetProductInfoDiscountedResponse.class).execute("/v1/product/info/discounted", request);
    }

    @Override
    public V1ProductUpdateDiscountResponse productUpdateDiscount(V1ProductUpdateDiscountRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.pricesstocks.V1ProductUpdateDiscountResponse.class).execute("/v1/product/update/discount", request);
    }

}
