package com.syt.ozon4j.core.api.barcodeapi;

import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.http.OzonHttpClients;
import com.syt.ozon4j.model.barcodeapi.Barcodev1BarcodeDeleteRequest;
import com.syt.ozon4j.model.barcodeapi.Barcodev1BarcodeDeleteResponse;
import com.syt.ozon4j.model.barcodeapi.V1AddBarcodeRequest;
import com.syt.ozon4j.model.barcodeapi.V1AddBarcodeResponse;
import com.syt.ozon4j.model.barcodeapi.V1GenerateBarcodeRequest;
import com.syt.ozon4j.model.barcodeapi.V1GenerateBarcodeResponse;
import java.io.IOException;

/**
 * BarcodeAPI 相关接口（由 paths 生成）
 *
 * 共 3 个同步方法，失败抛 OzonErrorException。
 */
public interface BarcodeAPIApi {

    /**
     * Привязать штрихкод к товару
     *
     * POST /v1/barcode/add
     */
    V1AddBarcodeResponse addBarcode(V1AddBarcodeRequest request) throws OzonErrorException, IOException;

    /**
     * Отвязать штрихкод от товара
     *
     * POST /v1/barcode/delete
     */
    Barcodev1BarcodeDeleteResponse barcodeDelete(Barcodev1BarcodeDeleteRequest request) throws OzonErrorException, IOException;

    /**
     * Создать штрихкод для товара
     *
     * POST /v1/barcode/generate
     */
    V1GenerateBarcodeResponse generateBarcode(V1GenerateBarcodeRequest request) throws OzonErrorException, IOException;

}
