package io.github.syttz.ozon4j.core.api.performance.ad;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.performance.ad.Empty;
import io.github.syttz.ozon4j.model.performance.ad.ExtcampaignCalculateDynamicBudgetRequest;
import io.github.syttz.ozon4j.model.performance.ad.ExtcampaignCalculateDynamicBudgetResponse;
import io.github.syttz.ozon4j.model.performance.ad.ExtcampaignCampaign;
import io.github.syttz.ozon4j.model.performance.ad.ExtcampaignCampaignID;
import io.github.syttz.ozon4j.model.performance.ad.ExtcampaignCreateProductCampaignRequestV2CPC;
import io.github.syttz.ozon4j.model.performance.ad.ExtcampaignPatchProductCampaignRequest;
import java.io.IOException;

/**
 * Ad 相关接口（由 paths 生成）
 *
 * 共 5 个同步方法，失败抛 OzonErrorException。
 */
public interface AdApi {

    /**
     * Создать кампанию с оплатой за клики
     *
     * POST /api/client/campaign/cpc/v2/product
     */
    ExtcampaignCampaignID createProductCampaignCPCV2(ExtcampaignCreateProductCampaignRequestV2CPC request) throws OzonErrorException, IOException;

    /**
     * Рассчитать минимальный бюджет кампании
     *
     * POST /external/api/dynamic_budget
     */
    ExtcampaignCalculateDynamicBudgetResponse calculateDynamicBudget(ExtcampaignCalculateDynamicBudgetRequest request) throws OzonErrorException, IOException;

    /**
     * Активировать кампанию
     *
     * POST /api/client/campaign/{campaignId}/activate
     */
    ExtcampaignCampaign activateCampaign(Empty request, String campaignId) throws OzonErrorException, IOException;

    /**
     * Выключить кампанию
     *
     * POST /api/client/campaign/{campaignId}/deactivate
     */
    ExtcampaignCampaign deactivateCampaign(Empty request, String campaignId) throws OzonErrorException, IOException;

    /**
     * Параметры кампании
     *
     * PATCH /api/client/campaign/{campaignId}
     */
    ExtcampaignCampaignID patchProductCampaign(ExtcampaignPatchProductCampaignRequest request, String campaignId) throws OzonErrorException, IOException;

}
