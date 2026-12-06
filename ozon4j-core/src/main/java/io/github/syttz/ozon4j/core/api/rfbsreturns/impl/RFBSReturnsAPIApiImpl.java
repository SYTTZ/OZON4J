package io.github.syttz.ozon4j.core.api.rfbsreturns.impl;

import io.github.syttz.ozon4j.core.api.rfbsreturns.RFBSReturnsAPIApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.rfbsreturns.V1ReturnsRfbsActionSetRequest;
import io.github.syttz.ozon4j.model.rfbsreturns.V2ReturnsRfbsGetRequest;
import io.github.syttz.ozon4j.model.rfbsreturns.V2ReturnsRfbsGetResponse;
import io.github.syttz.ozon4j.model.rfbsreturns.V2ReturnsRfbsListRequest;
import io.github.syttz.ozon4j.model.rfbsreturns.V2ReturnsRfbsListResponse;
import java.io.IOException;

/**
 * RFBSReturnsAPIApi 的默认实现（OkHttp 异步）
 */
public class RFBSReturnsAPIApiImpl implements RFBSReturnsAPIApi {

    private final OzonHttpClient httpClient;

    public RFBSReturnsAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V2ReturnsRfbsListResponse returnsRfbsListV2(V2ReturnsRfbsListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.rfbsreturns.V2ReturnsRfbsListResponse.class).execute("/v2/returns/rfbs/list", request);
    }

    @Override
    public V2ReturnsRfbsGetResponse returnsRfbsGetV2(V2ReturnsRfbsGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.rfbsreturns.V2ReturnsRfbsGetResponse.class).execute("/v2/returns/rfbs/get", request);
    }

    @Override
    public OzonHttpClient.Empty returnsRfbsActionSet(V1ReturnsRfbsActionSetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/returns/rfbs/action/set", request);
    }

}
