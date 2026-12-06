package io.github.syttz.ozon4j.core.api.fbo.impl;

import io.github.syttz.ozon4j.core.api.fbo.FBOApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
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
 * FBOApi 的默认实现（OkHttp 异步）
 */
public class FBOApiImpl implements FBOApi {

    private final OzonHttpClient httpClient;

    public FBOApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V2FboPostingListResponse getFboPostingList(PostingGetFboPostingListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbo.V2FboPostingListResponse.class).execute("/v2/posting/fbo/list", request);
    }

    @Override
    public Postingv3PostingFboListResponse postingFboList(Postingv3PostingFboListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbo.Postingv3PostingFboListResponse.class).execute("/v3/posting/fbo/list", request);
    }

    @Override
    public V2FboPostingResponse getFboPosting(PostingGetFboPostingRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbo.V2FboPostingResponse.class).execute("/v2/posting/fbo/get", request);
    }

    @Override
    public V1CancelReasonListResponseFbo getPostingFboCancelReasonList() throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbo.V1CancelReasonListResponseFbo.class).execute("/v1/posting/fbo/cancel-reason/list", null);
    }

    @Override
    public V1SupplyOrderStatusCounterResponse supplyOrderStatusCounter() throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbo.V1SupplyOrderStatusCounterResponse.class).execute("/v1/supply-order/status/counter", null);
    }

    @Override
    public V1GetSupplyOrderBundleResponse supplyOrderBundle(V1GetSupplyOrderBundleRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderBundleResponse.class).execute("/v1/supply-order/bundle", request);
    }

    @Override
    public V3SupplyOrderListResponse supplyOrderList(V3SupplyOrderListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbo.V3SupplyOrderListResponse.class).execute("/v3/supply-order/list", request);
    }

    @Override
    public V3SupplyOrderGetResponse supplyOrderGet(V3SupplyOrderGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbo.V3SupplyOrderGetResponse.class).execute("/v3/supply-order/get", request);
    }

    @Override
    public V1GetSupplyOrderTimeslotsResponse getSupplyOrderTimeslots(V1GetSupplyOrderTimeslotsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderTimeslotsResponse.class).execute("/v1/supply-order/timeslot/get", request);
    }

    @Override
    public Supplyorderv2SupplyOrderTimeslotListResponse supplyOrderTimeslotList(Supplyorderv2SupplyOrderTimeslotListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbo.Supplyorderv2SupplyOrderTimeslotListResponse.class).execute("/v2/supply-order/timeslot/list", request);
    }

    @Override
    public V1UpdateSupplyOrderTimeslotResponse updateSupplyOrderTimeslot(V1UpdateSupplyOrderTimeslotRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbo.V1UpdateSupplyOrderTimeslotResponse.class).execute("/v1/supply-order/timeslot/update", request);
    }

    @Override
    public V1GetSupplyOrderTimeslotStatusResponse getSupplyOrderTimeslotStatus(V1GetSupplyOrderTimeslotStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbo.V1GetSupplyOrderTimeslotStatusResponse.class).execute("/v1/supply-order/timeslot/status", request);
    }

    @Override
    public V1SupplyOrderPassCreateResponse supplyOrderPassCreate(V1SupplyOrderPassCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbo.V1SupplyOrderPassCreateResponse.class).execute("/v1/supply-order/pass/create", request);
    }

    @Override
    public V1SupplyOrderPassStatusResponse supplyOrderPassStatus(V1SupplyOrderPassStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbo.V1SupplyOrderPassStatusResponse.class).execute("/v1/supply-order/pass/status", request);
    }

    @Override
    public V1SupplyOrderDetailsResponse supplyOrderDetails(V1SupplyOrderDetailsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbo.V1SupplyOrderDetailsResponse.class).execute("/v1/supply-order/details", request);
    }

    @Override
    public V1SupplierAvailableWarehousesResponse supplierAvailableWarehouses() throws OzonErrorException, IOException {
        return httpClient.get("/v1/supplier/available_warehouses", io.github.syttz.ozon4j.model.fbo.V1SupplierAvailableWarehousesResponse.class);
    }

}
