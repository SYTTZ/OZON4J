package io.github.syttz.ozon4j.core.api.receipt;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.receipt.V1GetReceiptRequest;
import io.github.syttz.ozon4j.model.receipt.V1GetReceiptResponse;
import io.github.syttz.ozon4j.model.receipt.V1ReceiptsSellerListRequest;
import io.github.syttz.ozon4j.model.receipt.V1ReceiptsSellerListResponse;
import io.github.syttz.ozon4j.model.receipt.V1UploadReceiptResponse;
import java.io.IOException;

/**
 * Receipt 相关接口（由 paths 生成）
 *
 * 共 3 个同步方法，失败抛 OzonErrorException。
 */
public interface ReceiptApi {

    /**
     * Получить чек в формате PDF
     *
     * POST /v1/receipts/get
     */
    V1GetReceiptResponse getReceipt(V1GetReceiptRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список чеков продавца
     *
     * POST /v1/receipts/seller/list
     */
    V1ReceiptsSellerListResponse receiptsSellerList(V1ReceiptsSellerListRequest request) throws OzonErrorException, IOException;

    /**
     * Загрузить чек
     *
     * POST /v1/receipts/upload
     *
     * 注意：该接口请求体是 multipart/form-data，本 SDK 暂不支持，调用固定返回失败。请用通用兜底自行组装。
     */
    @Deprecated
    V1UploadReceiptResponse uploadReceipt() throws OzonErrorException, IOException;

}
