package io.github.syttz.ozon4j.core.api.supplyorder.impl;

import io.github.syttz.ozon4j.core.api.supplyorder.SupplyOrderAPIApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActAcceptRequest;
import io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActAcceptResponse;
import io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActAcceptStatusRequest;
import io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActAcceptStatusResponse;
import io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActProductGetRequest;
import io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActProductGetResponse;
import io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActSummaryGetRequest;
import io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActSummaryGetResponse;
import java.io.IOException;

/**
 * SupplyOrderAPIApi 的默认实现（OkHttp 异步）
 */
public class SupplyOrderAPIApiImpl implements SupplyOrderAPIApi {

    private final OzonHttpClient httpClient;

    public SupplyOrderAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public Supplyorderv1SupplyOrderActSummaryGetResponse supplyOrderActSummaryGet(Supplyorderv1SupplyOrderActSummaryGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActSummaryGetResponse.class).execute("/v1/supply-order/act/summary/get", request);
    }

    @Override
    public Supplyorderv1SupplyOrderActProductGetResponse supplyOrderActProductGet(Supplyorderv1SupplyOrderActProductGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActProductGetResponse.class).execute("/v1/supply-order/act/product/get", request);
    }

    @Override
    public Supplyorderv1SupplyOrderActAcceptResponse supplyOrderActAccept(Supplyorderv1SupplyOrderActAcceptRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActAcceptResponse.class).execute("/v1/supply-order/act/accept", request);
    }

    @Override
    public Supplyorderv1SupplyOrderActAcceptStatusResponse supplyOrderActAcceptStatus(Supplyorderv1SupplyOrderActAcceptStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActAcceptStatusResponse.class).execute("/v1/supply-order/act/accept/status", request);
    }

}
