package com.syt.ozon4j.core.api.returnapi.impl;

import com.syt.ozon4j.core.api.returnapi.ReturnAPIApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.pricingstrategy.V1Empty;
import com.syt.ozon4j.model.returnapi.V1GiveoutGetBarcodeResponse;
import com.syt.ozon4j.model.returnapi.V1GiveoutInfoRequest;
import com.syt.ozon4j.model.returnapi.V1GiveoutInfoResponse;
import com.syt.ozon4j.model.returnapi.V1GiveoutIsEnabledResponse;
import com.syt.ozon4j.model.returnapi.V1GiveoutListRequest;
import com.syt.ozon4j.model.returnapi.V1GiveoutListResponse;
import com.syt.ozon4j.model.returnapi.V1ReturnsCompanyFbsInfoRequest;
import com.syt.ozon4j.model.returnapi.V1ReturnsCompanyFbsInfoResponse;
import java.io.IOException;

/**
 * ReturnAPIApi 的默认实现（OkHttp 异步）
 */
public class ReturnAPIApiImpl implements ReturnAPIApi {

    private final OzonHttpClient httpClient;

    public ReturnAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1ReturnsCompanyFbsInfoResponse returnsCompanyFBSInfo(V1ReturnsCompanyFbsInfoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.returnapi.V1ReturnsCompanyFbsInfoResponse.class).execute("/v1/returns/company/fbs/info", request);
    }

    @Override
    public V1GiveoutIsEnabledResponse giveoutIsEnabled(V1Empty request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.returnapi.V1GiveoutIsEnabledResponse.class).execute("/v1/return/giveout/is-enabled", request);
    }

    @Override
    public V1GiveoutListResponse giveoutList(V1GiveoutListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.returnapi.V1GiveoutListResponse.class).execute("/v1/return/giveout/list", request);
    }

    @Override
    public V1GiveoutInfoResponse giveoutInfo(V1GiveoutInfoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.returnapi.V1GiveoutInfoResponse.class).execute("/v1/return/giveout/info", request);
    }

    @Override
    public V1GiveoutGetBarcodeResponse giveoutGetBarcode(V1Empty request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.returnapi.V1GiveoutGetBarcodeResponse.class).execute("/v1/return/giveout/barcode", request);
    }

    @Override
    public String giveoutGetPDF(V1Empty request) throws OzonErrorException, IOException {
        return newRequestExecutor(String.class).execute("/v1/return/giveout/get-pdf", request);
    }

    @Override
    public String giveoutGetPNG(V1Empty request) throws OzonErrorException, IOException {
        return newRequestExecutor(String.class).execute("/v1/return/giveout/get-png", request);
    }

    @Override
    public String giveoutBarcodeReset(V1Empty request) throws OzonErrorException, IOException {
        return newRequestExecutor(String.class).execute("/v1/return/giveout/barcode-reset", request);
    }

}
