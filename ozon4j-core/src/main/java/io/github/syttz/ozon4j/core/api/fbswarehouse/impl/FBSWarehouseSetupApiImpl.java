package io.github.syttz.ozon4j.core.api.fbswarehouse.impl;

import io.github.syttz.ozon4j.core.api.fbswarehouse.FBSWarehouseSetupApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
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
 * FBSWarehouseSetupApi 的默认实现（OkHttp 异步）
 */
public class FBSWarehouseSetupApiImpl implements FBSWarehouseSetupApi {

    private final OzonHttpClient httpClient;

    public FBSWarehouseSetupApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1ListDropOffPointsForCreateFBSWarehouseResponse listDropOffPointsForCreateFBSWarehouse(V1ListDropOffPointsForCreateFBSWarehouseRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbswarehouse.V1ListDropOffPointsForCreateFBSWarehouseResponse.class).execute("/v1/warehouse/fbs/create/drop-off/list", request);
    }

    @Override
    public V1ListDropOffPointsForUpdateFBSWarehouseResponse listDropOffPointsForUpdateFBSWarehouse(V1ListDropOffPointsForUpdateFBSWarehouseRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbswarehouse.V1ListDropOffPointsForUpdateFBSWarehouseResponse.class).execute("/v1/warehouse/fbs/update/drop-off/list", request);
    }

    @Override
    public V1WarehouseFbsCreateDropOffTimeslotListResponse warehouseFbsCreateDropOffTimeslotList(V1WarehouseFbsCreateDropOffTimeslotListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsCreateDropOffTimeslotListResponse.class).execute("/v1/warehouse/fbs/create/drop-off/timeslot/list", request);
    }

    @Override
    public V1WarehouseFbsUpdateDropOffTimeslotListResponse warehouseFbsUpdateDropOffTimeslotList(V1WarehouseFbsUpdateDropOffTimeslotListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsUpdateDropOffTimeslotListResponse.class).execute("/v1/warehouse/fbs/update/drop-off/timeslot/list", request);
    }

    @Override
    public V1WarehouseFbsCreatePickUpTimeslotListResponse warehouseFbsCreatePickUpTimeslotList(V1WarehouseFbsCreatePickUpTimeslotListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsCreatePickUpTimeslotListResponse.class).execute("/v1/warehouse/fbs/create/pick-up/timeslot/list", request);
    }

    @Override
    public V1WarehouseFbsUpdatePickUpTimeslotListResponse warehouseFbsUpdatePickUpTimeslotList(V1WarehouseFbsUpdatePickUpTimeslotListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsUpdatePickUpTimeslotListResponse.class).execute("/v1/warehouse/fbs/update/pick-up/timeslot/list", request);
    }

    @Override
    public V1CreateWarehouseFBSResponse createWarehouseFBS(V1CreateWarehouseFBSRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbswarehouse.V1CreateWarehouseFBSResponse.class).execute("/v1/warehouse/fbs/create", request);
    }

    @Override
    public String updateWarehouseFBS(V1UpdateWarehouseFBSRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(String.class).execute("/v1/warehouse/fbs/update", request);
    }

    @Override
    public String updateWarehouseFBSFirstMile(V1UpdateWarehouseFBSFirstMileRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(String.class).execute("/v1/warehouse/fbs/first-mile/update", request);
    }

    @Override
    public V1WarehouseFBSCreateReturnPointListResponse warehouseFBSCreateReturnPointList(V1WarehouseFBSCreateReturnPointListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSCreateReturnPointListResponse.class).execute("/v1/warehouse/fbs/create/return-point/list", request);
    }

    @Override
    public V1WarehouseFBSUpdateReturnPointListResponse warehouseFBSUpdateReturnPointList(V1WarehouseFBSUpdateReturnPointListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSUpdateReturnPointListResponse.class).execute("/v1/warehouse/fbs/update/return-point/list", request);
    }

    @Override
    public V1WarehouseFBSReturnMileInfoResponse warehouseFBSReturnMileInfo(V1WarehouseFBSReturnMileInfoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFBSReturnMileInfoResponse.class).execute("/v1/warehouse/fbs/return-mile/info", request);
    }

    @Override
    public V1WarehouseFbsReturnMileCheckResponse warehouseFbsReturnMileCheck(V1WarehouseFbsReturnMileCheckRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsReturnMileCheckResponse.class).execute("/v1/warehouse/fbs/return-mile/check", request);
    }

    @Override
    public OzonHttpClient.Empty warehouseFbsPickUpCourierCreate(V1WarehouseFbsPickUpCourierCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/warehouse/fbs/pickup/courier/create", request);
    }

    @Override
    public OzonHttpClient.Empty warehouseFbsPickUpCourierCancel(V1WarehouseFbsPickUpCourierCancelRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/warehouse/fbs/pickup/courier/cancel", request);
    }

    @Override
    public V1WarehouseFbsPickUpHistoryListResponse warehouseFbsPickUpHistoryList(V1WarehouseFbsPickUpHistoryListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsPickUpHistoryListResponse.class).execute("/v1/warehouse/fbs/pickup/history/list", request);
    }

    @Override
    public V1WarehouseFbsPickUpPlanningListResponse warehouseFbsPickUpPlanningList() throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbswarehouse.V1WarehouseFbsPickUpPlanningListResponse.class).execute("/v1/warehouse/fbs/pickup/planning/list", null);
    }

}
