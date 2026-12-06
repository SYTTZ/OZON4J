package io.github.syttz.ozon4j.core.api.receipt.impl;

import io.github.syttz.ozon4j.core.api.receipt.ReceiptApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.MultipartBody;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.receipt.V1GetReceiptRequest;
import io.github.syttz.ozon4j.model.receipt.V1GetReceiptResponse;
import io.github.syttz.ozon4j.model.receipt.V1ReceiptsSellerListRequest;
import io.github.syttz.ozon4j.model.receipt.V1ReceiptsSellerListResponse;
import io.github.syttz.ozon4j.model.receipt.V1UploadReceiptResponse;
import java.io.IOException;

/**
 * ReceiptApi 的默认实现（OkHttp 异步）
 */
public class ReceiptApiImpl implements ReceiptApi {

    private final OzonHttpClient httpClient;

    public ReceiptApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1GetReceiptResponse getReceipt(V1GetReceiptRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.receipt.V1GetReceiptResponse.class).execute("/v1/receipts/get", request);
    }

    @Override
    public V1ReceiptsSellerListResponse receiptsSellerList(V1ReceiptsSellerListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.receipt.V1ReceiptsSellerListResponse.class).execute("/v1/receipts/seller/list", request);
    }

    @Override
    public V1UploadReceiptResponse uploadReceipt(MultipartBody request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.receipt.V1UploadReceiptResponse.class).execute("/v1/receipts/upload", request);
    }

}
