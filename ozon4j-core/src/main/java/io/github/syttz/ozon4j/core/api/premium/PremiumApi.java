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
     * 发送消息
     *
     * POST /v1/chat/send/message
     */
    ChatChatSendMessageResponse chatSendMessage(ChatChatSendMessageRequest request) throws OzonErrorException, IOException;

    /**
     * 创建新的聊天
     *
     * POST /v1/chat/start
     */
    ChatChatStartResponse chatStart(ChatChatStartRequest request) throws OzonErrorException, IOException;

    /**
     * 标记消息为已读
     *
     * POST /v2/chat/read
     */
    V2ChatReadResponse chatReadV2(ChatRead request) throws OzonErrorException, IOException;

    /**
     * 分析数据
     *
     * POST /v1/analytics/data
     */
    AnalyticsAnalyticsGetDataResponse analyticsGetData(AnalyticsAnalyticsGetDataRequest request) throws OzonErrorException, IOException;

    /**
     * 获取有关我商品的请求信息
     *
     * POST /v1/analytics/product-queries
     */
    V1AnalyticsProductQueriesResponse analyticsProductQueries(V1AnalyticsProductQueriesRequest request) throws OzonErrorException, IOException;

    /**
     * 获取商品查询的详细信息
     *
     * POST /v1/analytics/product-queries/details
     */
    V1AnalyticsProductQueriesDetailsResponse analyticsProductQueriesDetails(V1AnalyticsProductQueriesDetailsRequest request) throws OzonErrorException, IOException;

    /**
     * 销售商品的日期报表
     *
     * POST /v1/finance/realization/by-day
     */
    GetRealizationReportByDayResponse getRealizationByDayReportV1(V1GetRealizationReportByDayRequest request) throws OzonErrorException, IOException;

    /**
     * 获取文本搜索列表
     *
     * POST /v1/search-queries/text
     */
    V1SearchQueriesTextResponse searchQueriesText(V1SearchQueriesTextRequest request) throws OzonErrorException, IOException;

    /**
     * 获取流行搜索查询列表
     *
     * POST /v1/search-queries/top
     */
    V1SearchQueriesTopResponse searchQueriesTop(V1SearchQueriesTopRequest request) throws OzonErrorException, IOException;

    /**
     * 获取有关商品价格的详细信息
     *
     * POST /v1/product/prices/details
     */
    V1ProductPricesDetailsResponse productPricesDetails(V1ProductPricesDetailsRequest request) throws OzonErrorException, IOException;

}
