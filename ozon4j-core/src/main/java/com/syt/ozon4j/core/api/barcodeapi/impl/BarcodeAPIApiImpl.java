package com.syt.ozon4j.core.api.barcodeapi.impl;

import com.syt.ozon4j.core.api.barcodeapi.BarcodeAPIApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.barcodeapi.Barcodev1BarcodeDeleteRequest;
import com.syt.ozon4j.model.barcodeapi.Barcodev1BarcodeDeleteResponse;
import com.syt.ozon4j.model.barcodeapi.V1AddBarcodeRequest;
import com.syt.ozon4j.model.barcodeapi.V1AddBarcodeResponse;
import com.syt.ozon4j.model.barcodeapi.V1GenerateBarcodeRequest;
import com.syt.ozon4j.model.barcodeapi.V1GenerateBarcodeResponse;
import java.io.IOException;

/**
 * BarcodeAPIApi 的默认实现（OkHttp 异步）
 */
public class BarcodeAPIApiImpl implements BarcodeAPIApi {

    private final OzonHttpClient httpClient;

    public BarcodeAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1AddBarcodeResponse addBarcode(V1AddBarcodeRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.barcodeapi.V1AddBarcodeResponse.class).execute("/v1/barcode/add", request);
    }

    @Override
    public Barcodev1BarcodeDeleteResponse barcodeDelete(Barcodev1BarcodeDeleteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.barcodeapi.Barcodev1BarcodeDeleteResponse.class).execute("/v1/barcode/delete", request);
    }

    @Override
    public V1GenerateBarcodeResponse generateBarcode(V1GenerateBarcodeRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.barcodeapi.V1GenerateBarcodeResponse.class).execute("/v1/barcode/generate", request);
    }

}
