package com.syt.ozon4j.core.api.apikey.impl;

import com.syt.ozon4j.core.api.apikey.APIkeyApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.apikey.V1RolesByTokenResponse;
import java.io.IOException;

/**
 * APIkeyApi 的默认实现（OkHttp 异步）
 */
public class APIkeyApiImpl implements APIkeyApi {

    private final OzonHttpClient httpClient;

    public APIkeyApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1RolesByTokenResponse rolesByToken() throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.apikey.V1RolesByTokenResponse.class).execute("/v1/roles", null);
    }

}
