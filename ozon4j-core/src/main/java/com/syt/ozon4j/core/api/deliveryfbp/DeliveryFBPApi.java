package com.syt.ozon4j.core.api.deliveryfbp;

import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.http.OzonHttpClients;
import com.syt.ozon4j.model.deliveryfbp.Postingv1PostingFbpListRequest;
import com.syt.ozon4j.model.deliveryfbp.Postingv1PostingFbpListResponse;
import com.syt.ozon4j.model.deliveryfbp.V1FbpArchiveGetRequest;
import com.syt.ozon4j.model.deliveryfbp.V1FbpArchiveGetResponse;
import com.syt.ozon4j.model.deliveryfbp.V1FbpArchiveListRequest;
import com.syt.ozon4j.model.deliveryfbp.V1FbpArchiveListResponse;
import com.syt.ozon4j.model.deliveryfbp.V1FbpCheckActStateRequest;
import com.syt.ozon4j.model.deliveryfbp.V1FbpCheckActStateResponse;
import com.syt.ozon4j.model.deliveryfbp.V1FbpCheckConsignmentNoteStateRequest;
import com.syt.ozon4j.model.deliveryfbp.V1FbpCheckConsignmentNoteStateResponse;
import com.syt.ozon4j.model.deliveryfbp.V1FbpCreateActRequest;
import com.syt.ozon4j.model.deliveryfbp.V1FbpCreateActResponse;
import com.syt.ozon4j.model.deliveryfbp.V1FbpCreateConsignmentNoteRequest;
import com.syt.ozon4j.model.deliveryfbp.V1FbpCreateConsignmentNoteResponse;
import com.syt.ozon4j.model.deliveryfbp.V1FbpCreateLabelRequest;
import com.syt.ozon4j.model.deliveryfbp.V1FbpCreateLabelResponse;
import com.syt.ozon4j.model.deliveryfbp.V1FbpGetLabelRequest;
import com.syt.ozon4j.model.deliveryfbp.V1FbpGetLabelResponse;
import com.syt.ozon4j.model.deliveryfbp.V1FbpOrderGetRequest;
import com.syt.ozon4j.model.deliveryfbp.V1FbpOrderGetResponse;
import com.syt.ozon4j.model.deliveryfbp.V1FbpOrderListRequest;
import com.syt.ozon4j.model.deliveryfbp.V1FbpOrderListResponse;
import java.io.IOException;

/**
 * DeliveryFBP 相关接口（由 paths 生成）
 *
 * 共 11 个同步方法，失败抛 OzonErrorException。
 */
public interface DeliveryFBPApi {

    /**
     * Сгенерировать акт приёмки
     *
     * POST /v1/fbp/act-from/create
     */
    V1FbpCreateActResponse fbpCreateAct(V1FbpCreateActRequest request) throws OzonErrorException, IOException;

    /**
     * Получить статус генерации акта приёмки
     *
     * POST /v1/fbp/act-from/get
     */
    V1FbpCheckActStateResponse fbpCheckActState(V1FbpCheckActStateRequest request) throws OzonErrorException, IOException;

    /**
     * Сгенерировать транспортную накладную
     *
     * POST /v1/fbp/act-to/create
     */
    V1FbpCreateConsignmentNoteResponse fbpCreateConsignmentNote(V1FbpCreateConsignmentNoteRequest request) throws OzonErrorException, IOException;

    /**
     * Получить статус генерации транспортной накладной
     *
     * POST /v1/fbp/act-to/get
     */
    V1FbpCheckConsignmentNoteStateResponse fbpCheckConsignmentNoteState(V1FbpCheckConsignmentNoteStateRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о завершённой поставке
     *
     * POST /v1/fbp/archive/get
     */
    V1FbpArchiveGetResponse fbpArchiveGet(V1FbpArchiveGetRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список завершённых поставок
     *
     * POST /v1/fbp/archive/list
     */
    V1FbpArchiveListResponse fbpArchiveList(V1FbpArchiveListRequest request) throws OzonErrorException, IOException;

    /**
     * Cоздать задание на генерацию этикеток
     *
     * POST /v1/fbp/label/create
     */
    V1FbpCreateLabelResponse fbpCreateLabel(V1FbpCreateLabelRequest request) throws OzonErrorException, IOException;

    /**
     * Получить статус задания на генерацию этикеток
     *
     * POST /v1/fbp/label/get
     */
    V1FbpGetLabelResponse fbpGetLabel(V1FbpGetLabelRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о конкретной поставке
     *
     * POST /v1/fbp/order/get
     */
    V1FbpOrderGetResponse fbpOrderGet(V1FbpOrderGetRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список поставок
     *
     * POST /v1/fbp/order/list
     */
    V1FbpOrderListResponse fbpOrderList(V1FbpOrderListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список отправлений
     *
     * POST /v1/posting/fbp/list
     */
    Postingv1PostingFbpListResponse postingFbpList(Postingv1PostingFbpListRequest request) throws OzonErrorException, IOException;

}
