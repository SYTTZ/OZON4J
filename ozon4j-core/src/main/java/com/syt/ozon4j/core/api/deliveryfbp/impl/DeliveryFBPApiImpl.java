package com.syt.ozon4j.core.api.deliveryfbp.impl;

import com.syt.ozon4j.core.api.deliveryfbp.DeliveryFBPApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.deliveryfbp.Postingv1PostingFbpListRequest;
import com.syt.ozon4j.model.deliveryfbp.Postingv1PostingFbpListResponse;
import com.syt.ozon4j.model.deliveryfbp.V1FbpArchiveGetRequest;
import com.syt.ozon4j.model.deliveryfbp.V1FbpArchiveGetResponse;
import com.syt.ozon4j.model.deliveryfbp.V1FbpArchiveListRequest;
import com.syt.ozon4j.model.deliveryfbp.V1FbpArchiveListResponse;
import com.syt.ozon4j.model.deliveryfbp.V1FbpCheckActStateRequest;
import com.syt.ozon4j.model.deliveryfbp.V1FbpCheckActStateResponse;
import com.syt.ozon4j.model.deliveryfbp.V1FbpCheckConsignmentNoteStateRequest;
import com.syt.ozon4j.model.deliveryfbp.V1FbpCheckConsignmentNoteStateResponse;
import com.syt.ozon4j.model.deliveryfbp.V1FbpCreateActRequest;
import com.syt.ozon4j.model.deliveryfbp.V1FbpCreateActResponse;
import com.syt.ozon4j.model.deliveryfbp.V1FbpCreateConsignmentNoteRequest;
import com.syt.ozon4j.model.deliveryfbp.V1FbpCreateConsignmentNoteResponse;
import com.syt.ozon4j.model.deliveryfbp.V1FbpCreateLabelRequest;
import com.syt.ozon4j.model.deliveryfbp.V1FbpCreateLabelResponse;
import com.syt.ozon4j.model.deliveryfbp.V1FbpGetLabelRequest;
import com.syt.ozon4j.model.deliveryfbp.V1FbpGetLabelResponse;
import com.syt.ozon4j.model.deliveryfbp.V1FbpOrderGetRequest;
import com.syt.ozon4j.model.deliveryfbp.V1FbpOrderGetResponse;
import com.syt.ozon4j.model.deliveryfbp.V1FbpOrderListRequest;
import com.syt.ozon4j.model.deliveryfbp.V1FbpOrderListResponse;
import java.io.IOException;

/**
 * DeliveryFBPApi 的默认实现（OkHttp 异步）
 */
public class DeliveryFBPApiImpl implements DeliveryFBPApi {

    private final OzonHttpClient httpClient;

    public DeliveryFBPApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1FbpCreateActResponse fbpCreateAct(V1FbpCreateActRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbp.V1FbpCreateActResponse.class).execute("/v1/fbp/act-from/create", request);
    }

    @Override
    public V1FbpCheckActStateResponse fbpCheckActState(V1FbpCheckActStateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbp.V1FbpCheckActStateResponse.class).execute("/v1/fbp/act-from/get", request);
    }

    @Override
    public V1FbpCreateConsignmentNoteResponse fbpCreateConsignmentNote(V1FbpCreateConsignmentNoteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbp.V1FbpCreateConsignmentNoteResponse.class).execute("/v1/fbp/act-to/create", request);
    }

    @Override
    public V1FbpCheckConsignmentNoteStateResponse fbpCheckConsignmentNoteState(V1FbpCheckConsignmentNoteStateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbp.V1FbpCheckConsignmentNoteStateResponse.class).execute("/v1/fbp/act-to/get", request);
    }

    @Override
    public V1FbpArchiveGetResponse fbpArchiveGet(V1FbpArchiveGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbp.V1FbpArchiveGetResponse.class).execute("/v1/fbp/archive/get", request);
    }

    @Override
    public V1FbpArchiveListResponse fbpArchiveList(V1FbpArchiveListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbp.V1FbpArchiveListResponse.class).execute("/v1/fbp/archive/list", request);
    }

    @Override
    public V1FbpCreateLabelResponse fbpCreateLabel(V1FbpCreateLabelRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbp.V1FbpCreateLabelResponse.class).execute("/v1/fbp/label/create", request);
    }

    @Override
    public V1FbpGetLabelResponse fbpGetLabel(V1FbpGetLabelRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbp.V1FbpGetLabelResponse.class).execute("/v1/fbp/label/get", request);
    }

    @Override
    public V1FbpOrderGetResponse fbpOrderGet(V1FbpOrderGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbp.V1FbpOrderGetResponse.class).execute("/v1/fbp/order/get", request);
    }

    @Override
    public V1FbpOrderListResponse fbpOrderList(V1FbpOrderListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbp.V1FbpOrderListResponse.class).execute("/v1/fbp/order/list", request);
    }

    @Override
    public Postingv1PostingFbpListResponse postingFbpList(Postingv1PostingFbpListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbp.Postingv1PostingFbpListResponse.class).execute("/v1/posting/fbp/list", request);
    }

}
