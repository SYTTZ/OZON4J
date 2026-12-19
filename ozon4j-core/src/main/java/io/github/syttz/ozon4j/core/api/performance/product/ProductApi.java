package io.github.syttz.ozon4j.core.api.performance.product;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.performance.product.ExtcampaignAddProductsRequest;
import io.github.syttz.ozon4j.model.performance.product.ExtcampaignDeleteProductsRequest;
import io.github.syttz.ozon4j.model.performance.product.ExtcampaignGetProductsCompetitiveBidsResponse;
import io.github.syttz.ozon4j.model.performance.product.ExtcampaignGetProductsResponseV2;
import io.github.syttz.ozon4j.model.performance.product.ExtcampaignUpdateProductsRequest;
import java.io.IOException;
import java.util.List;

/**
 * Product 相关接口（由 paths 生成）
 *
 * 共 5 个同步方法，失败抛 OzonErrorException。
 */
public interface ProductApi {

    /**
     * Добавить товары в кампанию
     *
     * POST /api/client/campaign/{campaignId}/products
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty addProducts(ExtcampaignAddProductsRequest request, String campaignId) throws OzonErrorException, IOException;

    /**
     * Обновить ставки товаров
     *
     * PUT /api/client/campaign/{campaignId}/products
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty updateProducts(ExtcampaignUpdateProductsRequest request, String campaignId) throws OzonErrorException, IOException;

    /**
     * Список товаров кампании
     *
     * GET /api/client/campaign/{campaignId}/v2/products
     */
    ExtcampaignGetProductsResponseV2 getProductsV2(String campaignId, Long page, Long pageSize) throws OzonErrorException, IOException;

    /**
     * Удалить товары из кампании
     *
     * POST /api/client/campaign/{campaignId}/products/delete
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty deleteProducts(ExtcampaignDeleteProductsRequest request, String campaignId) throws OzonErrorException, IOException;

    /**
     * Конкурентные ставки для товара
     *
     * GET /api/client/campaign/{campaignId}/products/bids/competitive
     */
    ExtcampaignGetProductsCompetitiveBidsResponse getProductsCompetitiveBids(String campaignId, List<String> skus) throws OzonErrorException, IOException;

}
