package com.syt.ozon4j.core.api.deliveryfbpdraft.impl;

import com.syt.ozon4j.core.api.deliveryfbpdraft.DeliveryFBPDraftApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.deliveryfbpdraft.V1FbpDraftGetRequest;
import com.syt.ozon4j.model.deliveryfbpdraft.V1FbpDraftGetResponse;
import com.syt.ozon4j.model.deliveryfbpdraft.V1FbpDraftListRequest;
import com.syt.ozon4j.model.deliveryfbpdraft.V1FbpDraftListResponse;
import com.syt.ozon4j.model.deliveryfbpdraft.V1FbpWarehouseListResponse;
import java.io.IOException;

/**
 * DeliveryFBPDraftApi 的默认实现（OkHttp 异步）
 */
public class DeliveryFBPDraftApiImpl implements DeliveryFBPDraftApi {

    private final OzonHttpClient httpClient;

    public DeliveryFBPDraftApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1FbpWarehouseListResponse fbpWarehouseList() throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbpdraft.V1FbpWarehouseListResponse.class).execute("/v1/fbp/warehouse/list", null);
    }

    @Override
    public V1FbpDraftGetResponse fbpDraftGet(V1FbpDraftGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbpdraft.V1FbpDraftGetResponse.class).execute("/v1/fbp/draft/get", request);
    }

    @Override
    public V1FbpDraftListResponse fbpDraftList(V1FbpDraftListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbpdraft.V1FbpDraftListResponse.class).execute("/v1/fbp/draft/list", request);
    }

}
