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
     * 更新仓库中的商品数量
     *
     * POST /v2/products/stocks
     */
    Productv2ProductsStocksResponse productsStocksV2(Productv2ProductsStocksRequest request) throws OzonErrorException, IOException;

    /**
     * 关于货物数量的信息
     *
     * POST /v4/product/info/stocks
     */
    V4GetProductInfoStocksResponse getProductInfoStocks(V4GetProductInfoStocksRequest request) throws OzonErrorException, IOException;

    /**
     * 获取FBO仓库剩余信息
     *
     * POST /v1/product/info/stocks-by-warehouse/fbo
     */
    Productv1GetProductInfoStocksByWarehouseFboResponse getProductInfoStocksByWarehouseFbo(Productv1GetProductInfoStocksByWarehouseFboRequest request) throws OzonErrorException, IOException;

    /**
     * 获取FBS和rFBS仓库剩余信息
     *
     * POST /v1/product/info/warehouse/stocks
     */
    V1ProductInfoWarehouseStocksResponse productInfoWarehouseStocks(V1ProductInfoWarehouseStocksRequest request) throws OzonErrorException, IOException;

    /**
     * 卖家仓库剩余的信息 (FBS和rFBS)
     *
     * POST /v1/product/info/stocks-by-warehouse/fbs
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：已被 /v2/product/info/stocks-by-warehouse/fbs 取代。
     *
     * @deprecated 已被 /v2/product/info/stocks-by-warehouse/fbs 取代，该接口在服务端已返回 404，请改用替代版本。
     */
    Productsv1GetProductInfoStocksByWarehouseFbsResponse productStocksByWarehouseFbs(Productsv1GetProductInfoStocksByWarehouseFbsRequest request) throws OzonErrorException, IOException;

    /**
     * 获取卖家仓库剩余的信息
     *
     * POST /v2/product/info/stocks-by-warehouse/fbs
     */
    V2GetProductInfoStocksByWarehouseFbsResponseV2 getProductInfoStocksByWarehouseFbsV2(V2GetProductInfoStocksByWarehouseFbsRequestV2 request) throws OzonErrorException, IOException;

    /**
     * 更新价格
     *
     * POST /v1/product/import/prices
     */
    ProductImportProductsPricesResponse importProductsPrices(ProductImportProductsPricesRequest request) throws OzonErrorException, IOException;

    /**
     * 最低价格的相关性计时器更新
     *
     * POST /v1/product/action/timer/update
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty actionTimerUpdate(V1ProductActionTimerUpdateRequest request) throws OzonErrorException, IOException;

    /**
     * 获得已设置的计时器状态
     *
     * POST /v1/product/action/timer/status
     */
    V1ProductActionTimerStatusResponse actionTimerStatus(V1ProductActionTimerStatusRequest request) throws OzonErrorException, IOException;

    /**
     * 获取商品价格信息
     *
     * POST /v5/product/info/prices
     */
    Productv5GetProductInfoPricesV5Response getProductInfoPrices(Productv5GetProductInfoPricesV5Request request) throws OzonErrorException, IOException;

    /**
     * 了解价格估值和价格估值商品的 SKU 基本商品信息
     *
     * POST /v1/product/info/discounted
     */
    V1GetProductInfoDiscountedResponse getProductInfoDiscounted(V1GetProductInfoDiscountedRequest request) throws OzonErrorException, IOException;

    /**
     * 设定价格价格的商品的折扣
     *
     * POST /v1/product/update/discount
     */
    V1ProductUpdateDiscountResponse productUpdateDiscount(V1ProductUpdateDiscountRequest request) throws OzonErrorException, IOException;

}
