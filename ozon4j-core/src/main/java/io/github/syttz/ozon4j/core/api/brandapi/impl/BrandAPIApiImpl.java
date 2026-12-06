package io.github.syttz.ozon4j.core.api.brandapi.impl;

import io.github.syttz.ozon4j.core.api.brandapi.BrandAPIApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.brandapi.BrandBrandCompanyCertificationListRequest;
import io.github.syttz.ozon4j.model.brandapi.BrandBrandCompanyCertificationListResponse;
import java.io.IOException;

/**
 * BrandAPIApi 的默认实现（OkHttp 异步）
 */
public class BrandAPIApiImpl implements BrandAPIApi {

    private final OzonHttpClient httpClient;

    public BrandAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public BrandBrandCompanyCertificationListResponse brandCompanyCertificationList(BrandBrandCompanyCertificationListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.brandapi.BrandBrandCompanyCertificationListResponse.class).execute("/v1/brand/company-certification/list", request);
    }

}
