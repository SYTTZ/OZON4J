package io.github.syttz.ozon4j.core.api.cancelreason;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListByOrderRequest;
import io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListByOrderResponse;
import io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListByPostingRequest;
import io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListByPostingResponse;
import io.github.syttz.ozon4j.model.cancelreason.V1CancelReasonListResponse;
import java.io.IOException;

/**
 * CancelReasonAPI 相关接口（由 paths 生成）
 *
 * 共 3 个同步方法，失败抛 OzonErrorException。
 */
public interface CancelReasonAPIApi {

    /**
     * Причины отмены отправлений
     *
     * POST /v1/cancel-reason/list
     */
    V1CancelReasonListResponse cancelReasonList() throws OzonErrorException, IOException;

    /**
     * Причины отмены заказа
     *
     * POST /v1/cancel-reason/list-by-order
     */
    V1CancelReasonListByOrderResponse cancelReasonListByOrder(V1CancelReasonListByOrderRequest request) throws OzonErrorException, IOException;

    /**
     * Причины отмены отправления
     *
     * POST /v1/cancel-reason/list-by-posting
     */
    V1CancelReasonListByPostingResponse cancelReasonListByPosting(V1CancelReasonListByPostingRequest request) throws OzonErrorException, IOException;

}
