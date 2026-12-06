package io.github.syttz.ozon4j.core.api.barcodeapi;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.barcodeapi.Barcodev1BarcodeDeleteRequest;
import io.github.syttz.ozon4j.model.barcodeapi.Barcodev1BarcodeDeleteResponse;
import io.github.syttz.ozon4j.model.barcodeapi.V1AddBarcodeRequest;
import io.github.syttz.ozon4j.model.barcodeapi.V1AddBarcodeResponse;
import io.github.syttz.ozon4j.model.barcodeapi.V1GenerateBarcodeRequest;
import io.github.syttz.ozon4j.model.barcodeapi.V1GenerateBarcodeResponse;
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
