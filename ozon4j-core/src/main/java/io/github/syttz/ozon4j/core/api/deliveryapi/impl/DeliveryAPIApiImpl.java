package io.github.syttz.ozon4j.core.api.deliveryapi.impl;

import io.github.syttz.ozon4j.core.api.deliveryapi.DeliveryAPIApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryCheckRequest;
import io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryCheckResponse;
import io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryCheckoutRequest;
import io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryCheckoutResponse;
import io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryMapRequest;
import io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryMapResponse;
import io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryPointInfoRequest;
import io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryPointInfoResponse;
import io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryPointListRequest;
import io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryPointListResponse;
import java.io.IOException;

/**
 * DeliveryAPIApi 的默认实现（OkHttp 异步）
 */
public class DeliveryAPIApiImpl implements DeliveryAPIApi {

    private final OzonHttpClient httpClient;

    public DeliveryAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1DeliveryCheckResponse deliveryCheck(V1DeliveryCheckRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryCheckResponse.class).execute("/v1/delivery/check", request);
    }

    @Override
    public V1DeliveryCheckoutResponse deliveryCheckout(V1DeliveryCheckoutRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryCheckoutResponse.class).execute("/v2/delivery/checkout", request);
    }

    @Override
    public V1DeliveryMapResponse deliveryMap(V1DeliveryMapRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryMapResponse.class).execute("/v1/delivery/map", request);
    }

    @Override
    public V1DeliveryPointInfoResponse deliveryPointInfo(V1DeliveryPointInfoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryPointInfoResponse.class).execute("/v1/delivery/point/info", request);
    }

    @Override
    public V1DeliveryPointListResponse deliveryPointList(V1DeliveryPointListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryPointListResponse.class).execute("/v1/delivery/point/list", request);
    }

}
