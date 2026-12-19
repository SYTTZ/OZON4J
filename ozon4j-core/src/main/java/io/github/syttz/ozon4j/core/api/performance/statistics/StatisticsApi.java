package io.github.syttz.ozon4j.core.api.performance.statistics;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.performance.statistics.ExtstatStatisticsReport;
import io.github.syttz.ozon4j.model.performance.statistics.ExtstatStatisticsReportsList;
import io.github.syttz.ozon4j.model.performance.statistics.ExtstatStatisticsRequest;
import io.github.syttz.ozon4j.model.performance.statistics.ExtstatStatisticsRequestID;
import io.github.syttz.ozon4j.model.performance.statistics.ExtstatStatisticsResponse;
import io.github.syttz.ozon4j.model.performance.statistics.ExtstatStatisticsVideobannerRequest;
import io.github.syttz.ozon4j.model.performance.statistics.ExtstatisticsGenerateAllSkuPromoOrdersReportResponse;
import io.github.syttz.ozon4j.model.performance.statistics.ExtstatisticsGenerateAllSkuPromoProductsReportResponse;
import io.github.syttz.ozon4j.model.performance.statistics.ExtstatisticsSearchPromoProductsSKUStatisticsRequest;
import io.github.syttz.ozon4j.model.performance.statistics.ExtstatisticsSearchPromoProductsSKUStatisticsResponse;
import io.github.syttz.ozon4j.model.performance.statistics.ExtstatisticsStatisticsRequest;
import io.github.syttz.ozon4j.model.performance.statistics.ExtstatisticsStatisticsRequestID;
import java.io.IOException;
import java.util.List;

/**
 * Statistics 相关接口（由 paths 生成）
 *
 * 共 17 个同步方法，失败抛 OzonErrorException。
 */
public interface StatisticsApi {

    /**
     * Статистика по кампании
     *
     * POST /api/client/statistics
     */
    ExtstatStatisticsRequestID submitRequest(ExtstatStatisticsRequest request) throws OzonErrorException, IOException;

    /**
     * Статистика по показам видеобаннера
     *
     * POST /api/client/statistics/video
     */
    ExtstatStatisticsRequestID videoCampaignsSubmitRequest(ExtstatStatisticsVideobannerRequest request) throws OzonErrorException, IOException;

    /**
     * Отчёт по заказам
     *
     * POST /api/client/statistics/attribution
     */
    ExtstatStatisticsRequestID attributionSubmitRequest(ExtstatStatisticsRequest request) throws OzonErrorException, IOException;

    /**
     * Cтатус отчёта
     *
     * GET /api/client/statistics/{UUID}
     */
    ExtstatStatisticsResponse statisticsCheck(String UUID) throws OzonErrorException, IOException;

    /**
     * Список отчётов, сгенерированных через интерфейс
     *
     * GET /api/client/statistics/list
     */
    ExtstatStatisticsReportsList listReports(Long page, Long pageSize) throws OzonErrorException, IOException;

    /**
     * Список отчётов, сгенерированных через API
     *
     * GET /api/client/statistics/externallist
     */
    ExtstatStatisticsReportsList listReportsExternal(Long page, Long pageSize) throws OzonErrorException, IOException;

    /**
     * Получить отчёты
     *
     * GET /api/client/statistics/report
     */
    byte[] downloadStatistics(String UUID) throws OzonErrorException, IOException;

    /**
     * Статистика по медийным кампаниям
     *
     * GET /api/client/statistics/campaign/media
     */
    ExtstatStatisticsReport mediaCampaignList(List<String> campaignIds, String from, String to, String dateFrom, String dateTo) throws OzonErrorException, IOException;

    /**
     * Статистика по кампании Оплата за клик
     *
     * GET /api/client/statistics/campaign/product
     */
    ExtstatStatisticsReport productCampaignList(List<String> campaignIds, String from, String to, String dateFrom, String dateTo) throws OzonErrorException, IOException;

    /**
     * Статистика по расходу кампаний
     *
     * GET /api/client/statistics/expense
     */
    ExtstatStatisticsReport getCampaignExpense(List<String> campaignIds, String dateFrom, String dateTo) throws OzonErrorException, IOException;

    /**
     * Дневная статистика по кампаниям
     *
     * GET /api/client/statistics/daily
     */
    ExtstatStatisticsReport getCampaignDailyStats(List<String> campaignIds, String dateFrom, String dateTo) throws OzonErrorException, IOException;

    /**
     * Получить отчёт по заказам в оплате за заказ — выбранные товары
     *
     * POST /api/client/statistic/orders/generate
     */
    ExtstatStatisticsRequestID searchPromoOrdersReportSubmitRequest(java.util.Map<String, Object> request) throws OzonErrorException, IOException;

    /**
     * Получить отчёт по товарам в оплате за заказ — выбранные товары
     *
     * POST /api/client/statistic/products/generate
     */
    ExtstatStatisticsRequestID searchPromoProductsReportSubmitRequest(java.util.Map<String, Object> request) throws OzonErrorException, IOException;

    /**
     * Получить отчёт по заказам в оплате за заказ — все товары
     *
     * GET /api/client/statistics/all_sku_promo/orders/generate
     */
    ExtstatisticsGenerateAllSkuPromoOrdersReportResponse generateAllSkuPromoOrdersReport(String timeBounds_from, String timeBounds_to) throws OzonErrorException, IOException;

    /**
     * Получить отчёт по товарам в оплате за заказ — все товары
     *
     * GET /api/client/statistics/all_sku_promo/products/generate
     */
    ExtstatisticsGenerateAllSkuPromoProductsReportResponse generateAllSkuPromoProductsReport(String timeBounds_from, String timeBounds_to) throws OzonErrorException, IOException;

    /**
     * Отчёт по поисковым запросам
     *
     * POST /api/client/statistics/phrases
     */
    ExtstatisticsStatisticsRequestID statisticsPhrasesSubmitRequest2(ExtstatisticsStatisticsRequest request) throws OzonErrorException, IOException;

    /**
     * Получить статистику по товарам в оплате за клик
     *
     * POST /api/client/statistics/products/sku
     */
    ExtstatisticsSearchPromoProductsSKUStatisticsResponse searchPromoProductsSKUStatistics2(ExtstatisticsSearchPromoProductsSKUStatisticsRequest request) throws OzonErrorException, IOException;

}
