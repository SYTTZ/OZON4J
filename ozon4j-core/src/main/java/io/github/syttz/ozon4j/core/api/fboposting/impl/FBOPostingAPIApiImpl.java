package io.github.syttz.ozon4j.core.api.fboposting.impl;

import io.github.syttz.ozon4j.core.api.fboposting.FBOPostingAPIApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.fboposting.V1PostingCancelRequest;
import io.github.syttz.ozon4j.model.fboposting.V1PostingCancelResponse;
import io.github.syttz.ozon4j.model.fboposting.V1PostingCancelStatusRequest;
import io.github.syttz.ozon4j.model.fboposting.V1PostingCancelStatusResponse;
import io.github.syttz.ozon4j.model.fboposting.V1PostingMarksRequest;
import io.github.syttz.ozon4j.model.fboposting.V1PostingMarksResponse;
import java.io.IOException;

/**
 * FBOPostingAPIApi 的默认实现（OkHttp 异步）
 */
public class FBOPostingAPIApiImpl implements FBOPostingAPIApi {

    private final OzonHttpClient httpClient;

    public FBOPostingAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1PostingCancelResponse postingCancel(V1PostingCancelRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fboposting.V1PostingCancelResponse.class).execute("/v1/posting/cancel", request);
    }

    @Override
    public V1PostingCancelStatusResponse postingCancelStatus(V1PostingCancelStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fboposting.V1PostingCancelStatusResponse.class).execute("/v1/posting/cancel/status", request);
    }

    @Override
    public V1PostingMarksResponse postingMarks(V1PostingMarksRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fboposting.V1PostingMarksResponse.class).execute("/v1/posting/marks", request);
    }

}
