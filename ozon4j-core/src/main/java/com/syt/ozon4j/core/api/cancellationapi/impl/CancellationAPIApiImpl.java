package com.syt.ozon4j.core.api.cancellationapi.impl;

import com.syt.ozon4j.core.api.cancellationapi.CancellationAPIApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.cancellationapi.V2GetConditionalCancellationListV2Request;
import com.syt.ozon4j.model.cancellationapi.V2GetConditionalCancellationListV2Response;
import java.io.IOException;

/**
 * CancellationAPIApi 的默认实现（OkHttp 异步）
 */
public class CancellationAPIApiImpl implements CancellationAPIApi {

    private final OzonHttpClient httpClient;

    public CancellationAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V2GetConditionalCancellationListV2Response getConditionalCancellationListV2(V2GetConditionalCancellationListV2Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.cancellationapi.V2GetConditionalCancellationListV2Response.class).execute("/v2/conditional-cancellation/list", request);
    }

    @Override
    public OzonHttpClient.Empty conditionalCancellationApproveV2() throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v2/conditional-cancellation/approve", null);
    }

    @Override
    public OzonHttpClient.Empty conditionalCancellationRejectV2() throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v2/conditional-cancellation/reject", null);
    }

}
