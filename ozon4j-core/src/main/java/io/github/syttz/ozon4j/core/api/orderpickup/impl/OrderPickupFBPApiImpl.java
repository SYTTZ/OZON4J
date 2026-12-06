package io.github.syttz.ozon4j.core.api.orderpickup.impl;

import io.github.syttz.ozon4j.core.api.orderpickup.OrderPickupFBPApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.orderpickup.V1FbpOrderPickUpCancelRequest;
import io.github.syttz.ozon4j.model.orderpickup.V1FbpOrderPickUpCancelResponse;
import io.github.syttz.ozon4j.model.orderpickup.V1FbpOrderPickUpDlvEditRequest;
import io.github.syttz.ozon4j.model.orderpickup.V1FbpOrderPickUpDlvEditResponse;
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
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1FbpOrderPickUpCancelResponse fbpOrderPickUpCancel(V1FbpOrderPickUpCancelRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.orderpickup.V1FbpOrderPickUpCancelResponse.class).execute("/v1/fbp/order/pick-up/cancel", request);
    }

    @Override
    public V1FbpOrderPickUpDlvEditResponse fbpOrderPickUpDlvEdit(V1FbpOrderPickUpDlvEditRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.orderpickup.V1FbpOrderPickUpDlvEditResponse.class).execute("/v1/fbp/order/pick-up/dlv/edit", request);
    }

}
