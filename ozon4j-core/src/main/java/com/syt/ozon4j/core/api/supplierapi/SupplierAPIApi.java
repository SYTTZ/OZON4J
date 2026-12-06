package com.syt.ozon4j.core.api.supplierapi;

import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.http.OzonHttpClients;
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
 * SupplierAPI 相关接口（由 paths 生成）
 *
 * 共 4 个同步方法，失败抛 OzonErrorException。
 */
public interface SupplierAPIApi {

    /**
     * Создать или изменить счёт-фактуру
     *
     * POST /v2/invoice/create-or-update
     */
    V2InvoiceCreateOrUpdateV2Response invoiceCreateOrUpdateV2(V2InvoiceCreateOrUpdateV2Request request) throws OzonErrorException, IOException;

    /**
     * Загрузка счёта-фактуры
     *
     * POST /v1/invoice/file/upload
     */
    V1InvoiceFileUploadResponse upload(V1InvoiceFileUploadRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о счёте-фактуре
     *
     * POST /v2/invoice/get
     */
    V2InvoiceGetV2Response getV2(V1InvoiceGetRequest request) throws OzonErrorException, IOException;

    /**
     * Удалить ссылку на счёт-фактуру
     *
     * POST /v1/invoice/delete
     */
    V1InvoiceDeleteResponse delete(V1InvoiceDeleteRequest request) throws OzonErrorException, IOException;

}
