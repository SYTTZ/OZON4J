package io.github.syttz.ozon4j.core.api.performance.searchpromo;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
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
import java.io.IOException;

/**
 * Search-Promo 相关接口（由 paths 生成）
 *
 * 共 12 个同步方法，失败抛 OzonErrorException。
 */
public interface SearchPromoApi {

    /**
     * Список товаров в продвижении в оплате за заказ
     *
     * POST /api/client/campaign/search_promo/v2/products
     */
    ExtcampaignListSearchPromoProductsResponseV2 listSearchPromoProductsV2(ExtcampaignListSearchPromoProductsRequestV2 request) throws OzonErrorException, IOException;

    /**
     * Рекомендованные ставки для товаров
     *
     * POST /api/client/search_promo/bids/recommendation
     */
    ExtcampaignGetProductsRecommendedBidsResponse getProductsRecommendedBids(ExtcampaignGetProductsRecommendedBidsRequest request) throws OzonErrorException, IOException;

    /**
     * Установить ставку на товар
     *
     * POST /api/client/campaign/search_promo/v2/bids/set
     */
    ExtcampaignSetSearchPromoBidsResponseV2extcampaignSetSearchPromoBidsResponseV2 setSearchPromoBidsV2(ExtcampaignSetSearchPromoBidsRequestV2 request) throws OzonErrorException, IOException;

    /**
     * Получить фиксированные ставки для товаров
     *
     * POST /api/client/search_promo/get_cpo_min_bids
     */
    ExtcampaignGetCPOMinBidsResponse getCPOMinBids(ExtcampaignGetProductsRecommendedBidsRequest request) throws OzonErrorException, IOException;

    /**
     * Включить продвижение товара в оплате за заказ
     *
     * POST /api/client/search_promo/product/enable
     */
    ExtcampaignBatchEnableProductsResponseextcampaignBatchEnableProductsResponse batchEnableProducts(ExtcampaignBatchEnableProductsRequest request) throws OzonErrorException, IOException;

    /**
     * Отключить продвижение товара в оплате за заказ
     *
     * POST /api/client/search_promo/product/disable
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty batchDisableProducts(ExtcampaignBatchDisableProductsRequest request) throws OzonErrorException, IOException;

    /**
     * Удалить товар из продвижения в оплате за заказ
     *
     * POST /api/client/campaign/search_promo/v2/bids/delete
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty deleteSearchPromoBidsV2(ExtcampaignDeleteSearchPromoBidsRequestV2 request) throws OzonErrorException, IOException;

    /**
     * Включить продвижение в оплате за заказ — все товары
     *
     * GET /api/client/campaign/all_sku_promo/activate
     */
    ExtcampaignActivateAllSkuPromoCampaignResponse activateAllSkuPromoCampaign() throws OzonErrorException, IOException;

    /**
     * Выключить продвижение в оплате за заказ — все товары
     *
     * GET /api/client/campaign/all_sku_promo/deactivate
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty deactivateAllSkuPromoCampaign() throws OzonErrorException, IOException;

    /**
     * Установить ставку для продвижения в Оплате за заказ — все товары
     *
     * GET /api/client/campaign/all_sku_promo/set_bid
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty setAllSkuPromoCampaignBid2(String bid) throws OzonErrorException, IOException;

    /**
     * Включить продвижение товаров в акции «Морковск»
     *
     * POST /api/client/campaign/search_promo/carrots/enable
     */
    ExtcampaignBatchEnableCarrotsResponse batchEnableCarrots4(ExtcampaignBatchEnableCarrotsRequest request) throws OzonErrorException, IOException;

    /**
     * Отключить продвижение товаров в акции «Морковск»
     *
     * POST /api/client/campaign/search_promo/carrots/disable
     */
    ExtcampaignBatchDisableCarrotsResponse batchDisableCarrots4(ExtcampaignBatchDisableCarrotsRequest request) throws OzonErrorException, IOException;

}
