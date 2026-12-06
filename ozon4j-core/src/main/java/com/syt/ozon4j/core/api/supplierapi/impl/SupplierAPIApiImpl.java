package com.syt.ozon4j.core.api.supplierapi.impl;

import com.syt.ozon4j.core.api.supplierapi.SupplierAPIApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.supplierapi.V1InvoiceDeleteRequest;
import com.syt.ozon4j.model.supplierapi.V1InvoiceDeleteResponse;
import com.syt.ozon4j.model.supplierapi.V1InvoiceFileUploadRequest;
import com.syt.ozon4j.model.supplierapi.V1InvoiceFileUploadResponse;
import com.syt.ozon4j.model.supplierapi.V1InvoiceGetRequest;
import com.syt.ozon4j.model.supplierapi.V2InvoiceCreateOrUpdateV2Request;
import com.syt.ozon4j.model.supplierapi.V2InvoiceCreateOrUpdateV2Response;
import com.syt.ozon4j.model.supplierapi.V2InvoiceGetV2Response;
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
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V2InvoiceCreateOrUpdateV2Response invoiceCreateOrUpdateV2(V2InvoiceCreateOrUpdateV2Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.supplierapi.V2InvoiceCreateOrUpdateV2Response.class).execute("/v2/invoice/create-or-update", request);
    }

    @Override
    public V1InvoiceFileUploadResponse upload(V1InvoiceFileUploadRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.supplierapi.V1InvoiceFileUploadResponse.class).execute("/v1/invoice/file/upload", request);
    }

    @Override
    public V2InvoiceGetV2Response getV2(V1InvoiceGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.supplierapi.V2InvoiceGetV2Response.class).execute("/v2/invoice/get", request);
    }

    @Override
    public V1InvoiceDeleteResponse delete(V1InvoiceDeleteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.supplierapi.V1InvoiceDeleteResponse.class).execute("/v1/invoice/delete", request);
    }

}
