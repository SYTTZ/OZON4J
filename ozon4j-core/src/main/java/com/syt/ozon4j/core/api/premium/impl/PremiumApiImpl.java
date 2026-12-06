package com.syt.ozon4j.core.api.premium.impl;

import com.syt.ozon4j.core.api.premium.PremiumApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.premium.AnalyticsAnalyticsGetDataRequest;
import com.syt.ozon4j.model.premium.AnalyticsAnalyticsGetDataResponse;
import com.syt.ozon4j.model.premium.ChatChatSendMessageRequest;
import com.syt.ozon4j.model.premium.ChatChatSendMessageResponse;
import com.syt.ozon4j.model.premium.ChatChatStartRequest;
import com.syt.ozon4j.model.premium.ChatChatStartResponse;
import com.syt.ozon4j.model.premium.ChatRead;
import com.syt.ozon4j.model.premium.GetRealizationReportByDayResponse;
import com.syt.ozon4j.model.premium.V1AnalyticsProductQueriesDetailsRequest;
import com.syt.ozon4j.model.premium.V1AnalyticsProductQueriesDetailsResponse;
import com.syt.ozon4j.model.premium.V1AnalyticsProductQueriesRequest;
import com.syt.ozon4j.model.premium.V1AnalyticsProductQueriesResponse;
import com.syt.ozon4j.model.premium.V1GetRealizationReportByDayRequest;
import com.syt.ozon4j.model.premium.V1ProductPricesDetailsRequest;
import com.syt.ozon4j.model.premium.V1ProductPricesDetailsResponse;
import com.syt.ozon4j.model.premium.V1SearchQueriesTextRequest;
import com.syt.ozon4j.model.premium.V1SearchQueriesTextResponse;
import com.syt.ozon4j.model.premium.V1SearchQueriesTopRequest;
import com.syt.ozon4j.model.premium.V1SearchQueriesTopResponse;
import com.syt.ozon4j.model.premium.V2ChatReadResponse;
import java.io.IOException;

/**
 * PremiumApi 的默认实现（OkHttp 异步）
 */
public class PremiumApiImpl implements PremiumApi {

    private final OzonHttpClient httpClient;

    public PremiumApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public ChatChatSendMessageResponse chatSendMessage(ChatChatSendMessageRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.premium.ChatChatSendMessageResponse.class).execute("/v1/chat/send/message", request);
    }

    @Override
    public ChatChatStartResponse chatStart(ChatChatStartRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.premium.ChatChatStartResponse.class).execute("/v1/chat/start", request);
    }

    @Override
    public V2ChatReadResponse chatReadV2(ChatRead request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.premium.V2ChatReadResponse.class).execute("/v2/chat/read", request);
    }

    @Override
    public AnalyticsAnalyticsGetDataResponse analyticsGetData(AnalyticsAnalyticsGetDataRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.premium.AnalyticsAnalyticsGetDataResponse.class).execute("/v1/analytics/data", request);
    }

    @Override
    public V1AnalyticsProductQueriesResponse analyticsProductQueries(V1AnalyticsProductQueriesRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.premium.V1AnalyticsProductQueriesResponse.class).execute("/v1/analytics/product-queries", request);
    }

    @Override
    public V1AnalyticsProductQueriesDetailsResponse analyticsProductQueriesDetails(V1AnalyticsProductQueriesDetailsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.premium.V1AnalyticsProductQueriesDetailsResponse.class).execute("/v1/analytics/product-queries/details", request);
    }

    @Override
    public GetRealizationReportByDayResponse getRealizationByDayReportV1(V1GetRealizationReportByDayRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.premium.GetRealizationReportByDayResponse.class).execute("/v1/finance/realization/by-day", request);
    }

    @Override
    public V1SearchQueriesTextResponse searchQueriesText(V1SearchQueriesTextRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.premium.V1SearchQueriesTextResponse.class).execute("/v1/search-queries/text", request);
    }

    @Override
    public V1SearchQueriesTopResponse searchQueriesTop(V1SearchQueriesTopRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.premium.V1SearchQueriesTopResponse.class).execute("/v1/search-queries/top", request);
    }

    @Override
    public V1ProductPricesDetailsResponse productPricesDetails(V1ProductPricesDetailsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.premium.V1ProductPricesDetailsResponse.class).execute("/v1/product/prices/details", request);
    }

}
