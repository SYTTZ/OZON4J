package io.github.syttz.ozon4j.core.api.sellerrating.impl;

import io.github.syttz.ozon4j.core.api.sellerrating.SellerRatingApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.pricingstrategy.V1Empty;
import io.github.syttz.ozon4j.model.sellerrating.V1GetFBSRatingIndexInfoV1Response;
import io.github.syttz.ozon4j.model.sellerrating.V1ListFBSRatingIndexPostingsV1Request;
import io.github.syttz.ozon4j.model.sellerrating.V1ListFBSRatingIndexPostingsV1Response;
import io.github.syttz.ozon4j.model.sellerrating.V1RatingHistoryV1Request;
import io.github.syttz.ozon4j.model.sellerrating.V1RatingHistoryV1Response;
import io.github.syttz.ozon4j.model.sellerrating.V1RatingSummaryV1Response;
import java.io.IOException;

/**
 * SellerRatingApi 的默认实现（OkHttp 异步）
 */
public class SellerRatingApiImpl implements SellerRatingApi {

    private final OzonHttpClient httpClient;

    public SellerRatingApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1RatingSummaryV1Response ratingSummaryV1(V1Empty request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.sellerrating.V1RatingSummaryV1Response.class).execute("/v1/rating/summary", request);
    }

    @Override
    public V1RatingHistoryV1Response ratingHistoryV1(V1RatingHistoryV1Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.sellerrating.V1RatingHistoryV1Response.class).execute("/v1/rating/history", request);
    }

    @Override
    public V1GetFBSRatingIndexInfoV1Response getFBSRatingIndexInfoV1() throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.sellerrating.V1GetFBSRatingIndexInfoV1Response.class).execute("/v1/rating/index/fbs/info", null);
    }

    @Override
    public V1ListFBSRatingIndexPostingsV1Response listFBSRatingIndexPostingsV1(V1ListFBSRatingIndexPostingsV1Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.sellerrating.V1ListFBSRatingIndexPostingsV1Response.class).execute("/v1/rating/index/fbs/posting/list", request);
    }

}
