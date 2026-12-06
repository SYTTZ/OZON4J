package io.github.syttz.ozon4j.core.api.premium;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.premium.AnalyticsAnalyticsGetDataRequest;
import io.github.syttz.ozon4j.model.premium.AnalyticsAnalyticsGetDataResponse;
import io.github.syttz.ozon4j.model.premium.ChatChatSendMessageRequest;
import io.github.syttz.ozon4j.model.premium.ChatChatSendMessageResponse;
import io.github.syttz.ozon4j.model.premium.ChatChatStartRequest;
import io.github.syttz.ozon4j.model.premium.ChatChatStartResponse;
import io.github.syttz.ozon4j.model.premium.ChatRead;
import io.github.syttz.ozon4j.model.premium.GetRealizationReportByDayResponse;
import io.github.syttz.ozon4j.model.premium.V1AnalyticsProductQueriesDetailsRequest;
import io.github.syttz.ozon4j.model.premium.V1AnalyticsProductQueriesDetailsResponse;
import io.github.syttz.ozon4j.model.premium.V1AnalyticsProductQueriesRequest;
import io.github.syttz.ozon4j.model.premium.V1AnalyticsProductQueriesResponse;
import io.github.syttz.ozon4j.model.premium.V1GetRealizationReportByDayRequest;
import io.github.syttz.ozon4j.model.premium.V1ProductPricesDetailsRequest;
import io.github.syttz.ozon4j.model.premium.V1ProductPricesDetailsResponse;
import io.github.syttz.ozon4j.model.premium.V1SearchQueriesTextRequest;
import io.github.syttz.ozon4j.model.premium.V1SearchQueriesTextResponse;
import io.github.syttz.ozon4j.model.premium.V1SearchQueriesTopRequest;
import io.github.syttz.ozon4j.model.premium.V1SearchQueriesTopResponse;
import io.github.syttz.ozon4j.model.premium.V2ChatReadResponse;
import java.io.IOException;

/**
 * Premium 相关接口（由 paths 生成）
 *
 * 共 10 个同步方法，失败抛 OzonErrorException。
 */
public interface PremiumApi {

    /**
     * Отправить сообщение
     *
     * POST /v1/chat/send/message
     */
    ChatChatSendMessageResponse chatSendMessage(ChatChatSendMessageRequest request) throws OzonErrorException, IOException;

    /**
     * Создать новый чат
     *
     * POST /v1/chat/start
     */
    ChatChatStartResponse chatStart(ChatChatStartRequest request) throws OzonErrorException, IOException;

    /**
     * Отметить сообщения как прочитанные
     *
     * POST /v2/chat/read
     */
    V2ChatReadResponse chatReadV2(ChatRead request) throws OzonErrorException, IOException;

    /**
     * Данные аналитики
     *
     * POST /v1/analytics/data
     */
    AnalyticsAnalyticsGetDataResponse analyticsGetData(AnalyticsAnalyticsGetDataRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о запросах моих товаров
     *
     * POST /v1/analytics/product-queries
     */
    V1AnalyticsProductQueriesResponse analyticsProductQueries(V1AnalyticsProductQueriesRequest request) throws OzonErrorException, IOException;

    /**
     * Получить детализацию запросов по товару
     *
     * POST /v1/analytics/product-queries/details
     */
    V1AnalyticsProductQueriesDetailsResponse analyticsProductQueriesDetails(V1AnalyticsProductQueriesDetailsRequest request) throws OzonErrorException, IOException;

    /**
     * Отчёт о реализации товаров за день
     *
     * POST /v1/finance/realization/by-day
     */
    GetRealizationReportByDayResponse getRealizationByDayReportV1(V1GetRealizationReportByDayRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список поисковых запросов по тексту
     *
     * POST /v1/search-queries/text
     */
    V1SearchQueriesTextResponse searchQueriesText(V1SearchQueriesTextRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список популярных поисковых запросов
     *
     * POST /v1/search-queries/top
     */
    V1SearchQueriesTopResponse searchQueriesTop(V1SearchQueriesTopRequest request) throws OzonErrorException, IOException;

    /**
     * Получить подробную информацию о ценах товаров
     *
     * POST /v1/product/prices/details
     */
    V1ProductPricesDetailsResponse productPricesDetails(V1ProductPricesDetailsRequest request) throws OzonErrorException, IOException;

}
