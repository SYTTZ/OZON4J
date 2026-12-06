package io.github.syttz.ozon4j.core.api.orderapi.impl;

import io.github.syttz.ozon4j.core.api.orderapi.OrderAPIApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.orderapi.Orderv1OrderCodeGetRequest;
import io.github.syttz.ozon4j.model.orderapi.Orderv1OrderCodeGetResponse;
import io.github.syttz.ozon4j.model.orderapi.V1OrderCancelCheckRequest;
import io.github.syttz.ozon4j.model.orderapi.V1OrderCancelCheckResponse;
import io.github.syttz.ozon4j.model.orderapi.V1OrderCancelRequest;
import io.github.syttz.ozon4j.model.orderapi.V1OrderCancelResponse;
import io.github.syttz.ozon4j.model.orderapi.V1OrderCancelStatusRequest;
import io.github.syttz.ozon4j.model.orderapi.V1OrderCancelStatusResponse;
import io.github.syttz.ozon4j.model.orderapi.V1OrderCreateRequest;
import io.github.syttz.ozon4j.model.orderapi.V1OrderCreateResponse;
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
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1OrderCancelResponse orderCancel(V1OrderCancelRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.orderapi.V1OrderCancelResponse.class).execute("/v1/order/cancel", request);
    }

    @Override
    public V1OrderCancelCheckResponse orderCancelCheck(V1OrderCancelCheckRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.orderapi.V1OrderCancelCheckResponse.class).execute("/v1/order/cancel/check", request);
    }

    @Override
    public V1OrderCancelStatusResponse orderCancelStatus(V1OrderCancelStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.orderapi.V1OrderCancelStatusResponse.class).execute("/v1/order/cancel/status", request);
    }

    @Override
    public V1OrderCreateResponse orderCreate(V1OrderCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.orderapi.V1OrderCreateResponse.class).execute("/v2/order/create", request);
    }

    @Override
    public Orderv1OrderCodeGetResponse orderCodeGet(Orderv1OrderCodeGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.orderapi.Orderv1OrderCodeGetResponse.class).execute("/v1/order/code/get", request);
    }

}
