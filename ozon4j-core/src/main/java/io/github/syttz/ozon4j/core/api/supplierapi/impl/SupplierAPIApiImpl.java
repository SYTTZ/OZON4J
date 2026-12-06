package io.github.syttz.ozon4j.core.api.supplierapi.impl;

import io.github.syttz.ozon4j.core.api.supplierapi.SupplierAPIApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.supplierapi.V1InvoiceDeleteRequest;
import io.github.syttz.ozon4j.model.supplierapi.V1InvoiceDeleteResponse;
import io.github.syttz.ozon4j.model.supplierapi.V1InvoiceFileUploadRequest;
import io.github.syttz.ozon4j.model.supplierapi.V1InvoiceFileUploadResponse;
import io.github.syttz.ozon4j.model.supplierapi.V1InvoiceGetRequest;
import io.github.syttz.ozon4j.model.supplierapi.V2InvoiceCreateOrUpdateV2Request;
import io.github.syttz.ozon4j.model.supplierapi.V2InvoiceCreateOrUpdateV2Response;
import io.github.syttz.ozon4j.model.supplierapi.V2InvoiceGetV2Response;
import java.io.IOException;

/**
 * SupplierAPIApi 的默认实现（OkHttp 异步）
 */
public class SupplierAPIApiImpl implements SupplierAPIApi {

    private final OzonHttpClient httpClient;

    public SupplierAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V2InvoiceCreateOrUpdateV2Response invoiceCreateOrUpdateV2(V2InvoiceCreateOrUpdateV2Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.supplierapi.V2InvoiceCreateOrUpdateV2Response.class).execute("/v2/invoice/create-or-update", request);
    }

    @Override
    public V1InvoiceFileUploadResponse upload(V1InvoiceFileUploadRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.supplierapi.V1InvoiceFileUploadResponse.class).execute("/v1/invoice/file/upload", request);
    }

    @Override
    public V2InvoiceGetV2Response getV2(V1InvoiceGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.supplierapi.V2InvoiceGetV2Response.class).execute("/v2/invoice/get", request);
    }

    @Override
    public V1InvoiceDeleteResponse delete(V1InvoiceDeleteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.supplierapi.V1InvoiceDeleteResponse.class).execute("/v1/invoice/delete", request);
    }

}
