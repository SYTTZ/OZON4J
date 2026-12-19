package io.github.syttz.ozon4j.core.api.performance.statistics.impl;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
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
import io.github.syttz.ozon4j.core.api.performance.statistics.StatisticsApi;
import java.io.IOException;
import java.util.List;

/**
 * StatisticsApi 的默认实现（OkHttp 异步）
 */
public class StatisticsApiImpl implements StatisticsApi {

    private final OzonHttpClient httpClient;

    public StatisticsApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态）。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public ExtstatStatisticsRequestID submitRequest(ExtstatStatisticsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.performance.statistics.ExtstatStatisticsRequestID.class).execute("/api/client/statistics", request);
    }

    @Override
    public ExtstatStatisticsRequestID videoCampaignsSubmitRequest(ExtstatStatisticsVideobannerRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.performance.statistics.ExtstatStatisticsRequestID.class).execute("/api/client/statistics/video", request);
    }

    @Override
    public ExtstatStatisticsRequestID attributionSubmitRequest(ExtstatStatisticsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.performance.statistics.ExtstatStatisticsRequestID.class).execute("/api/client/statistics/attribution", request);
    }

    @Override
    public ExtstatStatisticsResponse statisticsCheck(String UUID) throws OzonErrorException, IOException {
        return httpClient.get(io.github.syttz.ozon4j.core.http.UrlBuilder.path("/api/client/statistics/" + io.github.syttz.ozon4j.core.http.UrlBuilder.encode(UUID) + ""), io.github.syttz.ozon4j.model.performance.statistics.ExtstatStatisticsResponse.class);
    }

    @Override
    public ExtstatStatisticsReportsList listReports(Long page, Long pageSize) throws OzonErrorException, IOException {
        return httpClient.get(io.github.syttz.ozon4j.core.http.UrlBuilder.query("/api/client/statistics/list", "page", page, "pageSize", pageSize), io.github.syttz.ozon4j.model.performance.statistics.ExtstatStatisticsReportsList.class);
    }

    @Override
    public ExtstatStatisticsReportsList listReportsExternal(Long page, Long pageSize) throws OzonErrorException, IOException {
        return httpClient.get(io.github.syttz.ozon4j.core.http.UrlBuilder.query("/api/client/statistics/externallist", "page", page, "pageSize", pageSize), io.github.syttz.ozon4j.model.performance.statistics.ExtstatStatisticsReportsList.class);
    }

    @Override
    public byte[] downloadStatistics(String UUID) throws OzonErrorException, IOException {
        return httpClient.get(io.github.syttz.ozon4j.core.http.UrlBuilder.query("/api/client/statistics/report", "UUID", UUID), byte[].class);
    }

    @Override
    public ExtstatStatisticsReport mediaCampaignList(List<String> campaignIds, String from, String to, String dateFrom, String dateTo) throws OzonErrorException, IOException {
        return httpClient.get(io.github.syttz.ozon4j.core.http.UrlBuilder.query("/api/client/statistics/campaign/media", "campaignIds", campaignIds, "from", from, "to", to, "dateFrom", dateFrom, "dateTo", dateTo), io.github.syttz.ozon4j.model.performance.statistics.ExtstatStatisticsReport.class);
    }

    @Override
    public ExtstatStatisticsReport productCampaignList(List<String> campaignIds, String from, String to, String dateFrom, String dateTo) throws OzonErrorException, IOException {
        return httpClient.get(io.github.syttz.ozon4j.core.http.UrlBuilder.query("/api/client/statistics/campaign/product", "campaignIds", campaignIds, "from", from, "to", to, "dateFrom", dateFrom, "dateTo", dateTo), io.github.syttz.ozon4j.model.performance.statistics.ExtstatStatisticsReport.class);
    }

    @Override
    public ExtstatStatisticsReport getCampaignExpense(List<String> campaignIds, String dateFrom, String dateTo) throws OzonErrorException, IOException {
        return httpClient.get(io.github.syttz.ozon4j.core.http.UrlBuilder.query("/api/client/statistics/expense", "campaignIds", campaignIds, "dateFrom", dateFrom, "dateTo", dateTo), io.github.syttz.ozon4j.model.performance.statistics.ExtstatStatisticsReport.class);
    }

    @Override
    public ExtstatStatisticsReport getCampaignDailyStats(List<String> campaignIds, String dateFrom, String dateTo) throws OzonErrorException, IOException {
        return httpClient.get(io.github.syttz.ozon4j.core.http.UrlBuilder.query("/api/client/statistics/daily", "campaignIds", campaignIds, "dateFrom", dateFrom, "dateTo", dateTo), io.github.syttz.ozon4j.model.performance.statistics.ExtstatStatisticsReport.class);
    }

    @Override
    public ExtstatStatisticsRequestID searchPromoOrdersReportSubmitRequest(java.util.Map<String, Object> request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.performance.statistics.ExtstatStatisticsRequestID.class).execute("/api/client/statistic/orders/generate", request);
    }

    @Override
    public ExtstatStatisticsRequestID searchPromoProductsReportSubmitRequest(java.util.Map<String, Object> request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.performance.statistics.ExtstatStatisticsRequestID.class).execute("/api/client/statistic/products/generate", request);
    }

    @Override
    public ExtstatisticsGenerateAllSkuPromoOrdersReportResponse generateAllSkuPromoOrdersReport(String timeBounds_from, String timeBounds_to) throws OzonErrorException, IOException {
        return httpClient.get(io.github.syttz.ozon4j.core.http.UrlBuilder.query("/api/client/statistics/all_sku_promo/orders/generate", "timeBounds.from", timeBounds_from, "timeBounds.to", timeBounds_to), io.github.syttz.ozon4j.model.performance.statistics.ExtstatisticsGenerateAllSkuPromoOrdersReportResponse.class);
    }

    @Override
    public ExtstatisticsGenerateAllSkuPromoProductsReportResponse generateAllSkuPromoProductsReport(String timeBounds_from, String timeBounds_to) throws OzonErrorException, IOException {
        return httpClient.get(io.github.syttz.ozon4j.core.http.UrlBuilder.query("/api/client/statistics/all_sku_promo/products/generate", "timeBounds.from", timeBounds_from, "timeBounds.to", timeBounds_to), io.github.syttz.ozon4j.model.performance.statistics.ExtstatisticsGenerateAllSkuPromoProductsReportResponse.class);
    }

    @Override
    public ExtstatisticsStatisticsRequestID statisticsPhrasesSubmitRequest2(ExtstatisticsStatisticsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.performance.statistics.ExtstatisticsStatisticsRequestID.class).execute("/api/client/statistics/phrases", request);
    }

    @Override
    public ExtstatisticsSearchPromoProductsSKUStatisticsResponse searchPromoProductsSKUStatistics2(ExtstatisticsSearchPromoProductsSKUStatisticsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.performance.statistics.ExtstatisticsSearchPromoProductsSKUStatisticsResponse.class).execute("/api/client/statistics/products/sku", request);
    }

}
