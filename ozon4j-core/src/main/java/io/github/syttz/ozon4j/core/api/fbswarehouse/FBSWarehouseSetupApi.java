package io.github.syttz.ozon4j.core.api.fbswarehouse;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.fbswarehouse.V1CreateWarehouseFBSRequest;
import io.github.syttz.ozon4j.model.fbswarehouse.V1CreateWarehouseFBSResponse;
import io.github.syttz.ozon4j.model.fbswarehouse.V1ListDropOffPointsForCreateFBSWarehouseRequest;
import io.github.syttz.ozon4j.model.fbswarehouse.V1ListDropOffPointsForCreateFBSWarehouseResponse;
import io.github.syttz.ozon4j.model.fbswarehouse.V1ListDropOffPointsForUpdateFBSWarehouseRequest;
import io.github.syttz.ozon4j.model.fbswarehouse.V1ListDropOffPointsForUpdateFBSWarehouseResponse;
import io.github.syttz.ozon4j.model.fbswarehouse.V1UpdateWarehouseFBSFirstMileRequest;
import io.github.syttz.ozon4j.model.fbswarehouse.V1UpdateWarehouseFBSRequest;
import io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSCreateReturnPointListRequest;
import io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSCreateReturnPointListResponse;
import io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSReturnMileInfoRequest;
import io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSReturnMileInfoResponse;
import io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSUpdateReturnPointListRequest;
import io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSUpdateReturnPointListResponse;
import io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsCreateDropOffTimeslotListRequest;
import io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsCreateDropOffTimeslotListResponse;
import io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsCreatePickUpTimeslotListRequest;
import io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsCreatePickUpTimeslotListResponse;
import io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsPickUpCourierCancelRequest;
import io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsPickUpCourierCreateRequest;
import io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsPickUpHistoryListRequest;
import io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsPickUpHistoryListResponse;
import io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsPickUpPlanningListResponse;
import io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsReturnMileCheckRequest;
import io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsReturnMileCheckResponse;
import io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsUpdateDropOffTimeslotListRequest;
import io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsUpdateDropOffTimeslotListResponse;
import io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsUpdatePickUpTimeslotListRequest;
import io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsUpdatePickUpTimeslotListResponse;
import java.io.IOException;

/**
 * FBSWarehouseSetup 相关接口（由 paths 生成）
 *
 * 共 17 个同步方法，失败抛 OzonErrorException。
 */
public interface FBSWarehouseSetupApi {

    /**
     * Получить список drop-off пунктов для создания склада
     *
     * POST /v1/warehouse/fbs/create/drop-off/list
     */
    V1ListDropOffPointsForCreateFBSWarehouseResponse listDropOffPointsForCreateFBSWarehouse(V1ListDropOffPointsForCreateFBSWarehouseRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список drop-off пунктов для изменения информации склада
     *
     * POST /v1/warehouse/fbs/update/drop-off/list
     */
    V1ListDropOffPointsForUpdateFBSWarehouseResponse listDropOffPointsForUpdateFBSWarehouse(V1ListDropOffPointsForUpdateFBSWarehouseRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список таймслотов для создания склада с отгрузкой drop-off
     *
     * POST /v1/warehouse/fbs/create/drop-off/timeslot/list
     */
    V1WarehouseFbsCreateDropOffTimeslotListResponse warehouseFbsCreateDropOffTimeslotList(V1WarehouseFbsCreateDropOffTimeslotListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список таймслотов для обновления склада с отгрузкой drop-off
     *
     * POST /v1/warehouse/fbs/update/drop-off/timeslot/list
     */
    V1WarehouseFbsUpdateDropOffTimeslotListResponse warehouseFbsUpdateDropOffTimeslotList(V1WarehouseFbsUpdateDropOffTimeslotListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список таймслотов для создания склада с отгрузкой pick-up
     *
     * POST /v1/warehouse/fbs/create/pick-up/timeslot/list
     */
    V1WarehouseFbsCreatePickUpTimeslotListResponse warehouseFbsCreatePickUpTimeslotList(V1WarehouseFbsCreatePickUpTimeslotListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список таймслотов для обновления склада с отгрузкой pick-up
     *
     * POST /v1/warehouse/fbs/update/pick-up/timeslot/list
     */
    V1WarehouseFbsUpdatePickUpTimeslotListResponse warehouseFbsUpdatePickUpTimeslotList(V1WarehouseFbsUpdatePickUpTimeslotListRequest request) throws OzonErrorException, IOException;

    /**
     * Создать склад
     *
     * POST /v1/warehouse/fbs/create
     */
    V1CreateWarehouseFBSResponse createWarehouseFBS(V1CreateWarehouseFBSRequest request) throws OzonErrorException, IOException;

    /**
     * Обновить склад
     *
     * POST /v1/warehouse/fbs/update
     *
     * 二进制响应（如 PDF/PNG），以 Base64 文本返回。
     */
    String updateWarehouseFBS(V1UpdateWarehouseFBSRequest request) throws OzonErrorException, IOException;

    /**
     * Обновить первую милю
     *
     * POST /v1/warehouse/fbs/first-mile/update
     *
     * 二进制响应（如 PDF/PNG），以 Base64 文本返回。
     */
    String updateWarehouseFBSFirstMile(V1UpdateWarehouseFBSFirstMileRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список пунктов возврата для создания склада
     *
     * POST /v1/warehouse/fbs/create/return-point/list
     */
    V1WarehouseFBSCreateReturnPointListResponse warehouseFBSCreateReturnPointList(V1WarehouseFBSCreateReturnPointListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список пунктов возврата для обновления склада
     *
     * POST /v1/warehouse/fbs/update/return-point/list
     */
    V1WarehouseFBSUpdateReturnPointListResponse warehouseFBSUpdateReturnPointList(V1WarehouseFBSUpdateReturnPointListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о возвратной миле
     *
     * POST /v1/warehouse/fbs/return-mile/info
     */
    V1WarehouseFBSReturnMileInfoResponse warehouseFBSReturnMileInfo(V1WarehouseFBSReturnMileInfoRequest request) throws OzonErrorException, IOException;

    /**
     * Проверить необходимость установки возвратной мили на склад
     *
     * POST /v1/warehouse/fbs/return-mile/check
     */
    V1WarehouseFbsReturnMileCheckResponse warehouseFbsReturnMileCheck(V1WarehouseFbsReturnMileCheckRequest request) throws OzonErrorException, IOException;

    /**
     * Создать вызов курьера на забор отгрузки pick-up
     *
     * POST /v1/warehouse/fbs/pickup/courier/create
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty warehouseFbsPickUpCourierCreate(V1WarehouseFbsPickUpCourierCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Отменить вызов курьера на забор отгрузки pick-up
     *
     * POST /v1/warehouse/fbs/pickup/courier/cancel
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty warehouseFbsPickUpCourierCancel(V1WarehouseFbsPickUpCourierCancelRequest request) throws OzonErrorException, IOException;

    /**
     * Получить историю отгрузок курьерам
     *
     * POST /v1/warehouse/fbs/pickup/history/list
     */
    V1WarehouseFbsPickUpHistoryListResponse warehouseFbsPickUpHistoryList(V1WarehouseFbsPickUpHistoryListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список складов для планирования отгрузок курьеру
     *
     * POST /v1/warehouse/fbs/pickup/planning/list
     */
    V1WarehouseFbsPickUpPlanningListResponse warehouseFbsPickUpPlanningList() throws OzonErrorException, IOException;

}
