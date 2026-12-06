package com.syt.ozon4j.core.api.orderpickup.impl;

import com.syt.ozon4j.core.api.orderpickup.OrderPickupFBPApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.orderpickup.V1FbpOrderPickUpCancelRequest;
import com.syt.ozon4j.model.orderpickup.V1FbpOrderPickUpCancelResponse;
import com.syt.ozon4j.model.orderpickup.V1FbpOrderPickUpDlvEditRequest;
import com.syt.ozon4j.model.orderpickup.V1FbpOrderPickUpDlvEditResponse;
import java.io.IOException;

/**
 * OrderPickupFBPApi 的默认实现（OkHttp 异步）
 */
public class OrderPickupFBPApiImpl implements OrderPickupFBPApi {

    private final OzonHttpClient httpClient;

    public OrderPickupFBPApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1FbpOrderPickUpCancelResponse fbpOrderPickUpCancel(V1FbpOrderPickUpCancelRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.orderpickup.V1FbpOrderPickUpCancelResponse.class).execute("/v1/fbp/order/pick-up/cancel", request);
    }

    @Override
    public V1FbpOrderPickUpDlvEditResponse fbpOrderPickUpDlvEdit(V1FbpOrderPickUpDlvEditRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.orderpickup.V1FbpOrderPickUpDlvEditResponse.class).execute("/v1/fbp/order/pick-up/dlv/edit", request);
    }

}
