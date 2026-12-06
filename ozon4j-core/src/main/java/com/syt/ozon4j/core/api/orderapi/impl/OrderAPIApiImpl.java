package com.syt.ozon4j.core.api.orderapi.impl;

import com.syt.ozon4j.core.api.orderapi.OrderAPIApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.orderapi.Orderv1OrderCodeGetRequest;
import com.syt.ozon4j.model.orderapi.Orderv1OrderCodeGetResponse;
import com.syt.ozon4j.model.orderapi.V1OrderCancelCheckRequest;
import com.syt.ozon4j.model.orderapi.V1OrderCancelCheckResponse;
import com.syt.ozon4j.model.orderapi.V1OrderCancelRequest;
import com.syt.ozon4j.model.orderapi.V1OrderCancelResponse;
import com.syt.ozon4j.model.orderapi.V1OrderCancelStatusRequest;
import com.syt.ozon4j.model.orderapi.V1OrderCancelStatusResponse;
import com.syt.ozon4j.model.orderapi.V1OrderCreateRequest;
import com.syt.ozon4j.model.orderapi.V1OrderCreateResponse;
import java.io.IOException;

/**
 * OrderAPIApi 的默认实现（OkHttp 异步）
 */
public class OrderAPIApiImpl implements OrderAPIApi {

    private final OzonHttpClient httpClient;

    public OrderAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1OrderCancelResponse orderCancel(V1OrderCancelRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.orderapi.V1OrderCancelResponse.class).execute("/v1/order/cancel", request);
    }

    @Override
    public V1OrderCancelCheckResponse orderCancelCheck(V1OrderCancelCheckRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.orderapi.V1OrderCancelCheckResponse.class).execute("/v1/order/cancel/check", request);
    }

    @Override
    public V1OrderCancelStatusResponse orderCancelStatus(V1OrderCancelStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.orderapi.V1OrderCancelStatusResponse.class).execute("/v1/order/cancel/status", request);
    }

    @Override
    public V1OrderCreateResponse orderCreate(V1OrderCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.orderapi.V1OrderCreateResponse.class).execute("/v2/order/create", request);
    }

    @Override
    public Orderv1OrderCodeGetResponse orderCodeGet(Orderv1OrderCodeGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.orderapi.Orderv1OrderCodeGetResponse.class).execute("/v1/order/code/get", request);
    }

}
