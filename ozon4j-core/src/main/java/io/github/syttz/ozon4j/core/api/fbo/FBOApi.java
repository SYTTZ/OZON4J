package io.github.syttz.ozon4j.core.api.fbo;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.fbo.PostingGetFboPostingListRequest;
import io.github.syttz.ozon4j.model.fbo.PostingGetFboPostingRequest;
import io.github.syttz.ozon4j.model.fbo.Postingv3PostingFboListRequest;
import io.github.syttz.ozon4j.model.fbo.Postingv3PostingFboListResponse;
import io.github.syttz.ozon4j.model.fbo.Supplyorderv2SupplyOrderTimeslotListRequest;
import io.github.syttz.ozon4j.model.fbo.Supplyorderv2SupplyOrderTimeslotListResponse;
import io.github.syttz.ozon4j.model.fbo.V1CancelReasonListResponseFbo;
import io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderBundleRequest;
import io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderBundleResponse;
import io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderTimeslotStatusRequest;
import io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderTimeslotStatusResponse;
import io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderTimeslotsRequest;
import io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderTimeslotsResponse;
import io.github.syttz.ozon4j.model.fbo.V1SupplierAvailableWarehousesResponse;
import io.github.syttz.ozon4j.model.fbo.V1SupplyOrderDetailsRequest;
import io.github.syttz.ozon4j.model.fbo.V1SupplyOrderDetailsResponse;
import io.github.syttz.ozon4j.model.fbo.V1SupplyOrderPassCreateRequest;
import io.github.syttz.ozon4j.model.fbo.V1SupplyOrderPassCreateResponse;
import io.github.syttz.ozon4j.model.fbo.V1SupplyOrderPassStatusRequest;
import io.github.syttz.ozon4j.model.fbo.V1SupplyOrderPassStatusResponse;
import io.github.syttz.ozon4j.model.fbo.V1SupplyOrderStatusCounterResponse;
import io.github.syttz.ozon4j.model.fbo.V1UpdateSupplyOrderTimeslotRequest;
import io.github.syttz.ozon4j.model.fbo.V1UpdateSupplyOrderTimeslotResponse;
import io.github.syttz.ozon4j.model.fbo.V2FboPostingListResponse;
import io.github.syttz.ozon4j.model.fbo.V2FboPostingResponse;
import io.github.syttz.ozon4j.model.fbo.V3SupplyOrderGetRequest;
import io.github.syttz.ozon4j.model.fbo.V3SupplyOrderGetResponse;
import io.github.syttz.ozon4j.model.fbo.V3SupplyOrderListRequest;
import io.github.syttz.ozon4j.model.fbo.V3SupplyOrderListResponse;
import java.io.IOException;

/**
 * FBO 相关接口（由 paths 生成）
 *
 * 共 16 个同步方法，失败抛 OzonErrorException。
 */
public interface FBOApi {

    /**
     * Список отправлений
     *
     * POST /v2/posting/fbo/list
     */
    V2FboPostingListResponse getFboPostingList(PostingGetFboPostingListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список отправлений
     *
     * POST /v3/posting/fbo/list
     */
    Postingv3PostingFboListResponse postingFboList(Postingv3PostingFboListRequest request) throws OzonErrorException, IOException;

    /**
     * Информация об отправлении
     *
     * POST /v2/posting/fbo/get
     */
    V2FboPostingResponse getFboPosting(PostingGetFboPostingRequest request) throws OzonErrorException, IOException;

    /**
     * Причины отмены отправлений по схеме FBO
     *
     * POST /v1/posting/fbo/cancel-reason/list
     */
    V1CancelReasonListResponseFbo getPostingFboCancelReasonList() throws OzonErrorException, IOException;

    /**
     * Количество заявок по статусам
     *
     * POST /v1/supply-order/status/counter
     */
    V1SupplyOrderStatusCounterResponse supplyOrderStatusCounter() throws OzonErrorException, IOException;

    /**
     * Состав поставки или заявки на поставку
     *
     * POST /v1/supply-order/bundle
     */
    V1GetSupplyOrderBundleResponse supplyOrderBundle(V1GetSupplyOrderBundleRequest request) throws OzonErrorException, IOException;

    /**
     * Список заявок на поставку на склад Ozon
     *
     * POST /v3/supply-order/list
     */
    V3SupplyOrderListResponse supplyOrderList(V3SupplyOrderListRequest request) throws OzonErrorException, IOException;

    /**
     * Информация о заявке на поставку
     *
     * POST /v3/supply-order/get
     */
    V3SupplyOrderGetResponse supplyOrderGet(V3SupplyOrderGetRequest request) throws OzonErrorException, IOException;

    /**
     * Интервалы поставки
     *
     * POST /v1/supply-order/timeslot/get
     */
    V1GetSupplyOrderTimeslotsResponse getSupplyOrderTimeslots(V1GetSupplyOrderTimeslotsRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список доступных интервалов поставки
     *
     * POST /v2/supply-order/timeslot/list
     */
    Supplyorderv2SupplyOrderTimeslotListResponse supplyOrderTimeslotList(Supplyorderv2SupplyOrderTimeslotListRequest request) throws OzonErrorException, IOException;

    /**
     * Обновить интервал поставки
     *
     * POST /v1/supply-order/timeslot/update
     */
    V1UpdateSupplyOrderTimeslotResponse updateSupplyOrderTimeslot(V1UpdateSupplyOrderTimeslotRequest request) throws OzonErrorException, IOException;

    /**
     * Статус интервала поставки
     *
     * POST /v1/supply-order/timeslot/status
     */
    V1GetSupplyOrderTimeslotStatusResponse getSupplyOrderTimeslotStatus(V1GetSupplyOrderTimeslotStatusRequest request) throws OzonErrorException, IOException;

    /**
     * Указать данные о водителе и автомобиле
     *
     * POST /v1/supply-order/pass/create
     */
    V1SupplyOrderPassCreateResponse supplyOrderPassCreate(V1SupplyOrderPassCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Статус ввода данных о водителе и автомобиле
     *
     * POST /v1/supply-order/pass/status
     */
    V1SupplyOrderPassStatusResponse supplyOrderPassStatus(V1SupplyOrderPassStatusRequest request) throws OzonErrorException, IOException;

    /**
     * Получить подробную информацию о заявке на поставку
     *
     * POST /v1/supply-order/details
     */
    V1SupplyOrderDetailsResponse supplyOrderDetails(V1SupplyOrderDetailsRequest request) throws OzonErrorException, IOException;

    /**
     * Загруженность складов Ozon
     *
     * GET /v1/supplier/available_warehouses
     */
    V1SupplierAvailableWarehousesResponse supplierAvailableWarehouses() throws OzonErrorException, IOException;

}
