package com.syt.ozon4j.core.api.fboposting;

import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.http.OzonHttpClients;
import com.syt.ozon4j.model.fboposting.V1PostingCancelRequest;
import com.syt.ozon4j.model.fboposting.V1PostingCancelResponse;
import com.syt.ozon4j.model.fboposting.V1PostingCancelStatusRequest;
import com.syt.ozon4j.model.fboposting.V1PostingCancelStatusResponse;
import com.syt.ozon4j.model.fboposting.V1PostingMarksRequest;
import com.syt.ozon4j.model.fboposting.V1PostingMarksResponse;
import java.io.IOException;

/**
 * FboPostingAPI 相关接口（由 paths 生成）
 *
 * 共 3 个同步方法，失败抛 OzonErrorException。
 */
public interface FBOPostingAPIApi {

    /**
     * Отменить отправление из заказа
     *
     * POST /v1/posting/cancel
     */
    V1PostingCancelResponse postingCancel(V1PostingCancelRequest request) throws OzonErrorException, IOException;

    /**
     * Проверить статус отмены отправления
     *
     * POST /v1/posting/cancel/status
     */
    V1PostingCancelStatusResponse postingCancelStatus(V1PostingCancelStatusRequest request) throws OzonErrorException, IOException;

    /**
     * Получить маркировки экземпляров из отправления
     *
     * POST /v1/posting/marks
     */
    V1PostingMarksResponse postingMarks(V1PostingMarksRequest request) throws OzonErrorException, IOException;

}
