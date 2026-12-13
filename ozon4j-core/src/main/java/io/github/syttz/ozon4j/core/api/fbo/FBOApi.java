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
     * 发送列表
     *
     * POST /v2/posting/fbo/list
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：已被 /v3/posting/fbo/list 取代。
     *
     * @deprecated 已被 /v3/posting/fbo/list 取代，该接口在服务端已返回 404，请改用替代版本。
     */
    V2FboPostingListResponse getFboPostingList(PostingGetFboPostingListRequest request) throws OzonErrorException, IOException;

    /**
     * 获取发送列表
     *
     * POST /v3/posting/fbo/list
     */
    Postingv3PostingFboListResponse postingFboList(Postingv3PostingFboListRequest request) throws OzonErrorException, IOException;

    /**
     * 发送信息
     *
     * POST /v2/posting/fbo/get
     */
    V2FboPostingResponse getFboPosting(PostingGetFboPostingRequest request) throws OzonErrorException, IOException;

    /**
     * 根据FBO方案取消发送的原因
     *
     * POST /v1/posting/fbo/cancel-reason/list
     */
    V1CancelReasonListResponseFbo getPostingFboCancelReasonList() throws OzonErrorException, IOException;

    /**
     * 身份申请数量
     *
     * POST /v1/supply-order/status/counter
     */
    V1SupplyOrderStatusCounterResponse supplyOrderStatusCounter() throws OzonErrorException, IOException;

    /**
     * 供应或供应申请的组成
     *
     * POST /v1/supply-order/bundle
     */
    V1GetSupplyOrderBundleResponse supplyOrderBundle(V1GetSupplyOrderBundleRequest request) throws OzonErrorException, IOException;

    /**
     * 送到Ozon仓库的申请列表
     *
     * POST /v3/supply-order/list
     */
    V3SupplyOrderListResponse supplyOrderList(V3SupplyOrderListRequest request) throws OzonErrorException, IOException;

    /**
     * 关于供应申请的信息
     *
     * POST /v3/supply-order/get
     */
    V3SupplyOrderGetResponse supplyOrderGet(V3SupplyOrderGetRequest request) throws OzonErrorException, IOException;

    /**
     * 交付间隔
     *
     * POST /v1/supply-order/timeslot/get
     */
    V1GetSupplyOrderTimeslotsResponse getSupplyOrderTimeslots(V1GetSupplyOrderTimeslotsRequest request) throws OzonErrorException, IOException;

    /**
     * 获取可用的交付间隔列表
     *
     * POST /v2/supply-order/timeslot/list
     */
    Supplyorderv2SupplyOrderTimeslotListResponse supplyOrderTimeslotList(Supplyorderv2SupplyOrderTimeslotListRequest request) throws OzonErrorException, IOException;

    /**
     * 更新输送间隔
     *
     * POST /v1/supply-order/timeslot/update
     */
    V1UpdateSupplyOrderTimeslotResponse updateSupplyOrderTimeslot(V1UpdateSupplyOrderTimeslotRequest request) throws OzonErrorException, IOException;

    /**
     * 供应间隔状态
     *
     * POST /v1/supply-order/timeslot/status
     */
    V1GetSupplyOrderTimeslotStatusResponse getSupplyOrderTimeslotStatus(V1GetSupplyOrderTimeslotStatusRequest request) throws OzonErrorException, IOException;

    /**
     * 显示车手和车辆的数据
     *
     * POST /v1/supply-order/pass/create
     */
    V1SupplyOrderPassCreateResponse supplyOrderPassCreate(V1SupplyOrderPassCreateRequest request) throws OzonErrorException, IOException;

    /**
     * 输入关于司机和汽车的数据状态
     *
     * POST /v1/supply-order/pass/status
     */
    V1SupplyOrderPassStatusResponse supplyOrderPassStatus(V1SupplyOrderPassStatusRequest request) throws OzonErrorException, IOException;

    /**
     * 获取有关供应申请的详细信息
     *
     * POST /v1/supply-order/details
     */
    V1SupplyOrderDetailsResponse supplyOrderDetails(V1SupplyOrderDetailsRequest request) throws OzonErrorException, IOException;

    /**
     * 臭氧库的装载量
     *
     * GET /v1/supplier/available_warehouses
     */
    V1SupplierAvailableWarehousesResponse supplierAvailableWarehouses() throws OzonErrorException, IOException;

}
