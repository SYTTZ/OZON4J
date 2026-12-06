package com.syt.ozon4j.core.api.returnsapi.impl;

import com.syt.ozon4j.core.api.returnsapi.ReturnsAPIApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.returnsapi.V1GetReturnsListRequest;
import com.syt.ozon4j.model.returnsapi.V1GetReturnsListResponse;
import com.syt.ozon4j.model.returnsapi.V1ReturnsSettingsUtilizationHistoryResponse;
import com.syt.ozon4j.model.returnsapi.V1ReturnsSettingsUtilizationInfoResponse;
import com.syt.ozon4j.model.returnsapi.V1ReturnsSettingsUtilizationUpdateRequest;
import java.io.IOException;

/**
 * ReturnsAPIApi 的默认实现（OkHttp 异步）
 */
public class ReturnsAPIApiImpl implements ReturnsAPIApi {

    private final OzonHttpClient httpClient;

    public ReturnsAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1GetReturnsListResponse returnsList(V1GetReturnsListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.returnsapi.V1GetReturnsListResponse.class).execute("/v1/returns/list", request);
    }

    @Override
    public V1ReturnsSettingsUtilizationHistoryResponse utilizationHistory() throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.returnsapi.V1ReturnsSettingsUtilizationHistoryResponse.class).execute("/v1/returns/settings/utilization/history", null);
    }

    @Override
    public V1ReturnsSettingsUtilizationInfoResponse utilizationInfo() throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.returnsapi.V1ReturnsSettingsUtilizationInfoResponse.class).execute("/v1/returns/settings/utilization/info", null);
    }

    @Override
    public OzonHttpClient.Empty utilizationUpdate(V1ReturnsSettingsUtilizationUpdateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/returns/settings/utilization/update", request);
    }

}
