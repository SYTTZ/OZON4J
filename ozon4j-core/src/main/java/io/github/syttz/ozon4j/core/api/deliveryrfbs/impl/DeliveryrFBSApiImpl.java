package io.github.syttz.ozon4j.core.api.deliveryrfbs.impl;

import io.github.syttz.ozon4j.core.api.deliveryrfbs.DeliveryrFBSApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingDeliveredRequest;
import io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingDeliveringRequest;
import io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingLastMileRequest;
import io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingMoveStatusResponse;
import io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingTrackingNumberSetRequest;
import io.github.syttz.ozon4j.model.deliveryrfbs.V1PostingFbsTimeslotChangeRestrictionsRequest;
import io.github.syttz.ozon4j.model.deliveryrfbs.V1PostingFbsTimeslotChangeRestrictionsResponse;
import io.github.syttz.ozon4j.model.deliveryrfbs.V1PostingFbsTimeslotSetRequest;
import io.github.syttz.ozon4j.model.deliveryrfbs.V1PostingFbsTimeslotSetResponse;
import io.github.syttz.ozon4j.model.deliveryrfbs.V1SetPostingCutoffRequest;
import io.github.syttz.ozon4j.model.deliveryrfbs.V1SetPostingCutoffResponse;
import java.io.IOException;

/**
 * DeliveryrFBSApi 的默认实现（OkHttp 异步）
 */
public class DeliveryrFBSApiImpl implements DeliveryrFBSApi {

    private final OzonHttpClient httpClient;

    public DeliveryrFBSApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public PostingFbsPostingMoveStatusResponse fbsPostingTrackingNumberSet(PostingFbsPostingTrackingNumberSetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingMoveStatusResponse.class).execute("/v2/fbs/posting/tracking-number/set", request);
    }

    @Override
    public PostingFbsPostingMoveStatusResponse fbsPostingDelivering(PostingFbsPostingDeliveringRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingMoveStatusResponse.class).execute("/v2/fbs/posting/delivering", request);
    }

    @Override
    public PostingFbsPostingMoveStatusResponse fbsPostingLastMile(PostingFbsPostingLastMileRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingMoveStatusResponse.class).execute("/v2/fbs/posting/last-mile", request);
    }

    @Override
    public PostingFbsPostingMoveStatusResponse fbsPostingDelivered(PostingFbsPostingDeliveredRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingMoveStatusResponse.class).execute("/v2/fbs/posting/delivered", request);
    }

    @Override
    public V1PostingFbsTimeslotChangeRestrictionsResponse postingTimeslotChangeRestrictions(V1PostingFbsTimeslotChangeRestrictionsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.deliveryrfbs.V1PostingFbsTimeslotChangeRestrictionsResponse.class).execute("/v1/posting/fbs/timeslot/change-restrictions", request);
    }

    @Override
    public V1PostingFbsTimeslotSetResponse setPostingTimeslot(V1PostingFbsTimeslotSetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.deliveryrfbs.V1PostingFbsTimeslotSetResponse.class).execute("/v1/posting/fbs/timeslot/set", request);
    }

    @Override
    public V1SetPostingCutoffResponse setPostingCutoff(V1SetPostingCutoffRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.deliveryrfbs.V1SetPostingCutoffResponse.class).execute("/v1/posting/cutoff/set", request);
    }

}
