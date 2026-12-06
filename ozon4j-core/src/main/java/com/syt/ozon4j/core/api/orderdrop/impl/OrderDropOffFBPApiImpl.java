package com.syt.ozon4j.core.api.orderdrop.impl;

import com.syt.ozon4j.core.api.orderdrop.OrderDropOffFBPApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.orderdrop.V1FbpOrderDropOffCancelRequest;
import com.syt.ozon4j.model.orderdrop.V1FbpOrderDropOffCancelResponse;
import com.syt.ozon4j.model.orderdrop.V1FbpOrderDropOffDlvEditRequest;
import com.syt.ozon4j.model.orderdrop.V1FbpOrderDropOffDlvEditResponse;
import com.syt.ozon4j.model.orderdrop.V1FbpOrderDropOffTimetableRequest;
import com.syt.ozon4j.model.orderdrop.V1FbpOrderDropOffTimetableResponse;
import java.io.IOException;

/**
 * OrderDropOffFBPApi 的默认实现（OkHttp 异步）
 */
public class OrderDropOffFBPApiImpl implements OrderDropOffFBPApi {

    private final OzonHttpClient httpClient;

    public OrderDropOffFBPApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1FbpOrderDropOffCancelResponse fbpOrderDropOffCancel(V1FbpOrderDropOffCancelRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.orderdrop.V1FbpOrderDropOffCancelResponse.class).execute("/v1/fbp/order/drop-off/cancel", request);
    }

    @Override
    public V1FbpOrderDropOffDlvEditResponse fbpOrderDropOffDlvEdit(V1FbpOrderDropOffDlvEditRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.orderdrop.V1FbpOrderDropOffDlvEditResponse.class).execute("/v1/fbp/order/drop-off/dlv/edit", request);
    }

    @Override
    public V1FbpOrderDropOffTimetableResponse fbpOrderDropOffTimetable(V1FbpOrderDropOffTimetableRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.orderdrop.V1FbpOrderDropOffTimetableResponse.class).execute("/v1/fbp/order/drop-off/timetable", request);
    }

}
