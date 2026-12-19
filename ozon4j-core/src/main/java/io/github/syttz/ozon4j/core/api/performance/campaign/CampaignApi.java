package io.github.syttz.ozon4j.core.api.performance.campaign;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.performance.campaign.ExtcampaignBidBySKURequest;
import io.github.syttz.ozon4j.model.performance.campaign.ExtcampaignBidBySKUResponse;
import io.github.syttz.ozon4j.model.performance.campaign.ExtcampaignCampaignObjectsList;
import io.github.syttz.ozon4j.model.performance.campaign.ExtcampaignCampaignsList;
import io.github.syttz.ozon4j.model.performance.campaign.ExtcampaignListLimitsResponse;
import io.github.syttz.ozon4j.model.performance.campaign.ExtcampaignListProductsWithBonusesResponse;
import java.io.IOException;
import java.util.List;

/**
 * Campaign 相关接口（由 paths 生成）
 *
 * 共 5 个同步方法，失败抛 OzonErrorException。
 */
public interface CampaignApi {

    /**
     * Список кампаний
     *
     * GET /api/client/campaign
     */
    ExtcampaignCampaignsList listCampaigns(List<String> campaignIds, String advObjectType, String state, Long page, Long pageSize) throws OzonErrorException, IOException;

    /**
     * Список продвигаемых объектов в кампании
     *
     * GET /api/client/campaign/{campaignId}/objects
     */
    ExtcampaignCampaignObjectsList listCampaignObjects(String campaignId) throws OzonErrorException, IOException;

    /**
     * Лимиты ставок для инструментов продвижения
     *
     * GET /api/client/limits/list
     */
    ExtcampaignListLimitsResponse getLimitsList() throws OzonErrorException, IOException;

    /**
     * Минимальная ставка для товаров по SKU
     *
     * POST /api/client/min/sku
     */
    ExtcampaignBidBySKUResponse bidBySKU(ExtcampaignBidBySKURequest request) throws OzonErrorException, IOException;

    /**
     * Список товаров с бонусами
     *
     * GET /api/client/products_with_bonuses
     */
    ExtcampaignListProductsWithBonusesResponse listProductsWithBonuses2() throws OzonErrorException, IOException;

}
