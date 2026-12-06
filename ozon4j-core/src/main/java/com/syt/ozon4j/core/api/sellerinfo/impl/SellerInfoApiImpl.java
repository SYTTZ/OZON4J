package com.syt.ozon4j.core.api.sellerinfo.impl;

import com.syt.ozon4j.core.api.sellerinfo.SellerInfoApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.sellerinfo.V1SellerInfoResponse;
import com.syt.ozon4j.model.sellerinfo.V1SellerOzonLogisticsInfoResponse;
import java.io.IOException;

/**
 * SellerInfoApi 的默认实现（OkHttp 异步）
 */
public class SellerInfoApiImpl implements SellerInfoApi {

    private final OzonHttpClient httpClient;

    public SellerInfoApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1SellerInfoResponse sellerInfo() throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.sellerinfo.V1SellerInfoResponse.class).execute("/v1/seller/info", null);
    }

    @Override
    public V1SellerOzonLogisticsInfoResponse sellerOzonLogisticsInfo() throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.sellerinfo.V1SellerOzonLogisticsInfoResponse.class).execute("/v1/seller/ozon-logistics/info", null);
    }

}
