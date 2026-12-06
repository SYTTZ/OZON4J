package com.syt.ozon4j.core.api.orderdirect.impl;

import com.syt.ozon4j.core.api.orderdirect.OrderDirectFBPApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.orderdirect.Fbpv1FbpOrderDirectTplDlvEditRequest;
import com.syt.ozon4j.model.orderdirect.Fbpv1FbpOrderDirectTplDlvEditResponse;
import com.syt.ozon4j.model.orderdirect.V1FbpAvailableTimeslotListRequest;
import com.syt.ozon4j.model.orderdirect.V1FbpAvailableTimeslotListResponse;
import com.syt.ozon4j.model.orderdirect.V1FbpEditTimeslotRequest;
import com.syt.ozon4j.model.orderdirect.V1FbpEditTimeslotResponse;
import com.syt.ozon4j.model.orderdirect.V1FbpOrderDirectCancelRequest;
import com.syt.ozon4j.model.orderdirect.V1FbpOrderDirectCancelResponse;
import com.syt.ozon4j.model.orderdirect.V1FbpOrderDirectSellerDlvEditRequest;
import com.syt.ozon4j.model.orderdirect.V1FbpOrderDirectSellerDlvEditResponse;
import java.io.IOException;

/**
 * OrderDirectFBPApi 的默认实现（OkHttp 异步）
 */
public class OrderDirectFBPApiImpl implements OrderDirectFBPApi {

    private final OzonHttpClient httpClient;

    public OrderDirectFBPApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1FbpOrderDirectCancelResponse fbpOrderDirectCancel(V1FbpOrderDirectCancelRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.orderdirect.V1FbpOrderDirectCancelResponse.class).execute("/v1/fbp/order/direct/cancel", request);
    }

    @Override
    public V1FbpOrderDirectSellerDlvEditResponse fbpOrderDirectSellerDlvEdit(V1FbpOrderDirectSellerDlvEditRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.orderdirect.V1FbpOrderDirectSellerDlvEditResponse.class).execute("/v1/fbp/order/direct/seller-dlv/edit", request);
    }

    @Override
    public Fbpv1FbpOrderDirectTplDlvEditResponse fbpOrderDirectTplDlvEdit(Fbpv1FbpOrderDirectTplDlvEditRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.orderdirect.Fbpv1FbpOrderDirectTplDlvEditResponse.class).execute("/v1/fbp/order/direct/tpl-dlv/edit", request);
    }

    @Override
    public V1FbpEditTimeslotResponse fbpEditTimeslot(V1FbpEditTimeslotRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.orderdirect.V1FbpEditTimeslotResponse.class).execute("/v1/fbp/order/direct/timeslot/edit", request);
    }

    @Override
    public V1FbpAvailableTimeslotListResponse fbpAvailableTimeslotList(V1FbpAvailableTimeslotListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.orderdirect.V1FbpAvailableTimeslotListResponse.class).execute("/v1/fbp/order/direct/timeslot/list", request);
    }

}
