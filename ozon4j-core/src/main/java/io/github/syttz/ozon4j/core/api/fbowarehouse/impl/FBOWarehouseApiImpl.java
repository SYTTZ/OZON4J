package io.github.syttz.ozon4j.core.api.fbowarehouse.impl;

import io.github.syttz.ozon4j.core.api.fbowarehouse.FBOWarehouseApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.fbowarehouse.V1WarehouseOZONListRequest;
import io.github.syttz.ozon4j.model.fbowarehouse.V1WarehouseOZONListResponse;
import java.io.IOException;

/**
 * FBOWarehouseApi 的默认实现（OkHttp 异步）
 */
public class FBOWarehouseApiImpl implements FBOWarehouseApi {

    private final OzonHttpClient httpClient;

    public FBOWarehouseApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1WarehouseOZONListResponse warehouseOZONList(V1WarehouseOZONListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbowarehouse.V1WarehouseOZONListResponse.class).execute("/v1/warehouse/ozon/list", request);
    }

}
