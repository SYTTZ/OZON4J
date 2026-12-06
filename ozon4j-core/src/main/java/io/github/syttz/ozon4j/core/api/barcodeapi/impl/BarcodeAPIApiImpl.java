package io.github.syttz.ozon4j.core.api.barcodeapi.impl;

import io.github.syttz.ozon4j.core.api.barcodeapi.BarcodeAPIApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.barcodeapi.Barcodev1BarcodeDeleteRequest;
import io.github.syttz.ozon4j.model.barcodeapi.Barcodev1BarcodeDeleteResponse;
import io.github.syttz.ozon4j.model.barcodeapi.V1AddBarcodeRequest;
import io.github.syttz.ozon4j.model.barcodeapi.V1AddBarcodeResponse;
import io.github.syttz.ozon4j.model.barcodeapi.V1GenerateBarcodeRequest;
import io.github.syttz.ozon4j.model.barcodeapi.V1GenerateBarcodeResponse;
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
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1AddBarcodeResponse addBarcode(V1AddBarcodeRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.barcodeapi.V1AddBarcodeResponse.class).execute("/v1/barcode/add", request);
    }

    @Override
    public Barcodev1BarcodeDeleteResponse barcodeDelete(Barcodev1BarcodeDeleteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.barcodeapi.Barcodev1BarcodeDeleteResponse.class).execute("/v1/barcode/delete", request);
    }

    @Override
    public V1GenerateBarcodeResponse generateBarcode(V1GenerateBarcodeRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.barcodeapi.V1GenerateBarcodeResponse.class).execute("/v1/barcode/generate", request);
    }

}
