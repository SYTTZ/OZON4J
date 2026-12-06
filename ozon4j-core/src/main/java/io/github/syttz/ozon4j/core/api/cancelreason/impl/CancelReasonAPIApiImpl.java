package io.github.syttz.ozon4j.core.api.cancelreason.impl;

import io.github.syttz.ozon4j.core.api.cancelreason.CancelReasonAPIApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListByOrderRequest;
import io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListByOrderResponse;
import io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListByPostingRequest;
import io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListByPostingResponse;
import io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListResponse;
import java.io.IOException;

/**
 * CancelReasonAPIApi 的默认实现（OkHttp 异步）
 */
public class CancelReasonAPIApiImpl implements CancelReasonAPIApi {

    private final OzonHttpClient httpClient;

    public CancelReasonAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1CancelReasonListResponse cancelReasonList() throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListResponse.class).execute("/v1/cancel-reason/list", null);
    }

    @Override
    public V1CancelReasonListByOrderResponse cancelReasonListByOrder(V1CancelReasonListByOrderRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListByOrderResponse.class).execute("/v1/cancel-reason/list-by-order", request);
    }

    @Override
    public V1CancelReasonListByPostingResponse cancelReasonListByPosting(V1CancelReasonListByPostingRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListByPostingResponse.class).execute("/v1/cancel-reason/list-by-posting", request);
    }

}
