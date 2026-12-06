package io.github.syttz.ozon4j.core.api.receipt;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.MultipartBody;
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
     * 获取PDF格式的支票
     *
     * POST /v1/receipts/get
     */
    V1GetReceiptResponse getReceipt(V1GetReceiptRequest request) throws OzonErrorException, IOException;

    /**
     * 获取卖家的支票列表
     *
     * POST /v1/receipts/seller/list
     */
    V1ReceiptsSellerListResponse receiptsSellerList(V1ReceiptsSellerListRequest request) throws OzonErrorException, IOException;

    /**
     * 查询中
     *
     * POST /v1/receipts/upload
     *
     * 请求体是 multipart/form-data，用 {@code MultipartBody} 组装文件与文本分片。
     */
    V1UploadReceiptResponse uploadReceipt(MultipartBody request) throws OzonErrorException, IOException;

}
