package io.github.syttz.ozon4j.core.api.carriageapi;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerApproveRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerApproveResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerCancelRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerCancelResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerCreateRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerCreateResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerDocumentGetRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerDocumentGetResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerFillRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerFillResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerGetRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerGetResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerLabelGetRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerLabelGetResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerListRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerListResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerPlaceIntoRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerPlaceIntoResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerRemoveFromRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerRemoveFromResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerRemovePostingsRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerRemovePostingsResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerStatusGetRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerStatusGetResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerTaskInfoRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerTaskInfoResponse;
import java.io.IOException;

/**
 * CarriageAPI 相关接口（由 paths 生成）
 *
 * 共 13 个同步方法，失败抛 OzonErrorException。
 */
public interface CarriageAPIApi {

    /**
     * Создать грузоместо
     *
     * POST /v1/carriage/container/create
     */
    Carriagev1CarriageContainerCreateResponse carriageContainerCreate(Carriagev1CarriageContainerCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Наполнить грузоместо отправлениями
     *
     * POST /v1/carriage/container/fill
     */
    Carriagev1CarriageContainerFillResponse carriageContainerFill(Carriagev1CarriageContainerFillRequest request) throws OzonErrorException, IOException;

    /**
     * Подтвердить состав грузоместа
     *
     * POST /v1/carriage/container/approve
     */
    Carriagev1CarriageContainerApproveResponse carriageContainerApprove(Carriagev1CarriageContainerApproveRequest request) throws OzonErrorException, IOException;

    /**
     * Разместить коробки на палете
     *
     * POST /v1/carriage/container/place-into
     */
    Carriagev1CarriageContainerPlaceIntoResponse carriageContainerPlaceInto(Carriagev1CarriageContainerPlaceIntoRequest request) throws OzonErrorException, IOException;

    /**
     * Убрать отправления из грузоместа
     *
     * POST /v1/carriage/container/remove-postings
     */
    Carriagev1CarriageContainerRemovePostingsResponse carriageContainerRemovePostings(Carriagev1CarriageContainerRemovePostingsRequest request) throws OzonErrorException, IOException;

    /**
     * Убрать коробки с палеты
     *
     * POST /v1/carriage/container/remove-from
     */
    Carriagev1CarriageContainerRemoveFromResponse carriageContainerRemoveFrom(Carriagev1CarriageContainerRemoveFromRequest request) throws OzonErrorException, IOException;

    /**
     * Отменить грузоместо
     *
     * POST /v1/carriage/container/cancel
     */
    Carriagev1CarriageContainerCancelResponse carriageContainerCancel(Carriagev1CarriageContainerCancelRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список грузомест
     *
     * POST /v1/carriage/container/list
     */
    Carriagev1CarriageContainerListResponse carriageContainerList(Carriagev1CarriageContainerListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о грузоместах
     *
     * POST /v1/carriage/container/get
     */
    Carriagev1CarriageContainerGetResponse carriageContainerGet(Carriagev1CarriageContainerGetRequest request) throws OzonErrorException, IOException;

    /**
     * Получить статус грузомест FBS
     *
     * POST /v1/carriage/container/status/get
     */
    Carriagev1CarriageContainerStatusGetResponse carriageContainerStatusGet(Carriagev1CarriageContainerStatusGetRequest request) throws OzonErrorException, IOException;

    /**
     * Получить статус задачи грузового места
     *
     * POST /v1/carriage/container/task/info
     */
    Carriagev1CarriageContainerTaskInfoResponse carriageContainerTaskInfo(Carriagev1CarriageContainerTaskInfoRequest request) throws OzonErrorException, IOException;

    /**
     * Получить документы по грузоместам — ТрН и лист отгрузки
     *
     * POST /v1/carriage/container/document/get
     */
    Carriagev1CarriageContainerDocumentGetResponse carriageContainerDocumentGet(Carriagev1CarriageContainerDocumentGetRequest request) throws OzonErrorException, IOException;

    /**
     * Получить этикетку по грузоместам
     *
     * POST /v1/carriage/container/label/get
     */
    Carriagev1CarriageContainerLabelGetResponse carriageContainerLabelGet(Carriagev1CarriageContainerLabelGetRequest request) throws OzonErrorException, IOException;

}
