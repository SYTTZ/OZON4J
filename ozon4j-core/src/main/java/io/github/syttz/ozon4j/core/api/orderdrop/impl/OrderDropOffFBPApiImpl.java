package io.github.syttz.ozon4j.core.api.orderdrop.impl;

import io.github.syttz.ozon4j.core.api.orderdrop.OrderDropOffFBPApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffCancelRequest;
import io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffCancelResponse;
import io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffDlvEditRequest;
import io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffDlvEditResponse;
import io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffTimetableRequest;
import io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffTimetableResponse;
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
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1FbpOrderDropOffCancelResponse fbpOrderDropOffCancel(V1FbpOrderDropOffCancelRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffCancelResponse.class).execute("/v1/fbp/order/drop-off/cancel", request);
    }

    @Override
    public V1FbpOrderDropOffDlvEditResponse fbpOrderDropOffDlvEdit(V1FbpOrderDropOffDlvEditRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffDlvEditResponse.class).execute("/v1/fbp/order/drop-off/dlv/edit", request);
    }

    @Override
    public V1FbpOrderDropOffTimetableResponse fbpOrderDropOffTimetable(V1FbpOrderDropOffTimetableRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffTimetableResponse.class).execute("/v1/fbp/order/drop-off/timetable", request);
    }

}
