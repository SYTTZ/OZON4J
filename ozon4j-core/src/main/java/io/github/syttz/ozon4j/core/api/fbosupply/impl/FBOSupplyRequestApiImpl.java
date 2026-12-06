package io.github.syttz.ozon4j.core.api.fbosupply.impl;

import io.github.syttz.ozon4j.core.api.fbosupply.FBOSupplyRequestApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesDeleteRequest;
import io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesDeleteResponse;
import io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesDeleteStatusRequest;
import io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesDeleteStatusResponse;
import io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesGetRequest;
import io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesGetResponse;
import io.github.syttz.ozon4j.model.fbosupply.V1CargoesCreateRequest;
import io.github.syttz.ozon4j.model.fbosupply.V1CargoesCreateResponse;
import io.github.syttz.ozon4j.model.fbosupply.V1CargoesDeleteRequest;
import io.github.syttz.ozon4j.model.fbosupply.V1CargoesDeleteResponse;
import io.github.syttz.ozon4j.model.fbosupply.V1CargoesDeleteStatusRequest;
import io.github.syttz.ozon4j.model.fbosupply.V1CargoesDeleteStatusResponse;
import io.github.syttz.ozon4j.model.fbosupply.V1CargoesGetRequest;
import io.github.syttz.ozon4j.model.fbosupply.V1CargoesGetResponse;
import io.github.syttz.ozon4j.model.fbosupply.V1CargoesLabelCreateRequest;
import io.github.syttz.ozon4j.model.fbosupply.V1CargoesLabelCreateResponse;
import io.github.syttz.ozon4j.model.fbosupply.V1CargoesLabelGetRequest;
import io.github.syttz.ozon4j.model.fbosupply.V1CargoesLabelGetResponse;
import io.github.syttz.ozon4j.model.fbosupply.V1CargoesRulesGetRequest;
import io.github.syttz.ozon4j.model.fbosupply.V1CargoesRulesGetResponse;
import io.github.syttz.ozon4j.model.fbosupply.V1DraftClusterListRequest;
import io.github.syttz.ozon4j.model.fbosupply.V1DraftClusterListResponse;
import io.github.syttz.ozon4j.model.fbosupply.V1DraftCreateCommonResponse;
import io.github.syttz.ozon4j.model.fbosupply.V1DraftCrossdockCreateRequest;
import io.github.syttz.ozon4j.model.fbosupply.V1DraftDirectCreateRequest;
import io.github.syttz.ozon4j.model.fbosupply.V1DraftGetWarehouseFboListRequest;
import io.github.syttz.ozon4j.model.fbosupply.V1DraftGetWarehouseFboListResponse;
import io.github.syttz.ozon4j.model.fbosupply.V1DraftMultiClusterCreateRequest;
import io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderCancelRequest;
import io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderCancelResponse;
import io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderCancelStatusRequest;
import io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderCancelStatusResponse;
import io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateRequest;
import io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateResponse;
import io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateStatusRequest;
import io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateStatusResponse;
import io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateValidationRequest;
import io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateValidationResponse;
import io.github.syttz.ozon4j.model.fbosupply.V1WarehouseFboSellerListResponse;
import io.github.syttz.ozon4j.model.fbosupply.V2CargoesCreateInfoV2Request;
import io.github.syttz.ozon4j.model.fbosupply.V2CargoesCreateInfoV2Response;
import io.github.syttz.ozon4j.model.fbosupply.V2DraftClusterListResponse;
import io.github.syttz.ozon4j.model.fbosupply.V2DraftCreateInfoRequest;
import io.github.syttz.ozon4j.model.fbosupply.V2DraftCreateInfoResponse;
import io.github.syttz.ozon4j.model.fbosupply.V2DraftSupplyCreateRequest;
import io.github.syttz.ozon4j.model.fbosupply.V2DraftSupplyCreateResponse;
import io.github.syttz.ozon4j.model.fbosupply.V2DraftSupplyCreateStatusRequest;
import io.github.syttz.ozon4j.model.fbosupply.V2DraftSupplyCreateStatusResponse;
import io.github.syttz.ozon4j.model.fbosupply.V2DraftTimeslotInfoRequest;
import io.github.syttz.ozon4j.model.fbosupply.V2DraftTimeslotInfoResponse;
import java.io.IOException;

/**
 * FBOSupplyRequestApi 的默认实现（OkHttp 异步）
 */
public class FBOSupplyRequestApiImpl implements FBOSupplyRequestApi {

    private final OzonHttpClient httpClient;

    public FBOSupplyRequestApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1DraftClusterListResponse draftClusterList(V1DraftClusterListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V1DraftClusterListResponse.class).execute("/v1/cluster/list", request);
    }

    @Override
    public V2DraftClusterListResponse draftClusterList2() throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V2DraftClusterListResponse.class).execute("/v2/cluster/list", null);
    }

    @Override
    public V1DraftGetWarehouseFboListResponse draftGetWarehouseFboList(V1DraftGetWarehouseFboListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V1DraftGetWarehouseFboListResponse.class).execute("/v1/warehouse/fbo/list", request);
    }

    @Override
    public V1DraftCreateCommonResponse draftCrossdockCreate(V1DraftCrossdockCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V1DraftCreateCommonResponse.class).execute("/v1/draft/crossdock/create", request);
    }

    @Override
    public V1DraftCreateCommonResponse draftDirectCreate(V1DraftDirectCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V1DraftCreateCommonResponse.class).execute("/v1/draft/direct/create", request);
    }

    @Override
    public V1DraftCreateCommonResponse draftMultiClusterCreate(V1DraftMultiClusterCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V1DraftCreateCommonResponse.class).execute("/v1/draft/multi-cluster/create", request);
    }

    @Override
    public V2DraftCreateInfoResponse draftCreateInfo(V2DraftCreateInfoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V2DraftCreateInfoResponse.class).execute("/v2/draft/create/info", request);
    }

    @Override
    public V2DraftTimeslotInfoResponse draftTimeslotInfo(V2DraftTimeslotInfoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V2DraftTimeslotInfoResponse.class).execute("/v2/draft/timeslot/info", request);
    }

    @Override
    public V1CargoesCreateResponse cargoesCreate(V1CargoesCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V1CargoesCreateResponse.class).execute("/v1/cargoes/create", request);
    }

    @Override
    public V2CargoesCreateInfoV2Response cargoesCreateInfoV2(V2CargoesCreateInfoV2Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V2CargoesCreateInfoV2Response.class).execute("/v2/cargoes/create/info", request);
    }

    @Override
    public V1CargoesGetResponse cargoesGet(V1CargoesGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V1CargoesGetResponse.class).execute("/v1/cargoes/get", request);
    }

    @Override
    public Cargoesv2CargoesGetResponse cargoesGetV2(Cargoesv2CargoesGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesGetResponse.class).execute("/v2/cargoes/get", request);
    }

    @Override
    public V1CargoesDeleteResponse cargoesDelete(V1CargoesDeleteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V1CargoesDeleteResponse.class).execute("/v1/cargoes/delete", request);
    }

    @Override
    public Cargoesv2CargoesDeleteResponse cargoesDeleteV2(Cargoesv2CargoesDeleteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesDeleteResponse.class).execute("/v2/cargoes/delete", request);
    }

    @Override
    public V1CargoesDeleteStatusResponse cargoesDeleteStatus(V1CargoesDeleteStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V1CargoesDeleteStatusResponse.class).execute("/v1/cargoes/delete/status", request);
    }

    @Override
    public Cargoesv2CargoesDeleteStatusResponse cargoesDeleteStatusV2(Cargoesv2CargoesDeleteStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.Cargoesv2CargoesDeleteStatusResponse.class).execute("/v2/cargoes/delete/status", request);
    }

    @Override
    public V1CargoesRulesGetResponse cargoesRulesGet(V1CargoesRulesGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V1CargoesRulesGetResponse.class).execute("/v1/cargoes/rules/get", request);
    }

    @Override
    public V1CargoesLabelCreateResponse cargoesLabelCreate(V1CargoesLabelCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V1CargoesLabelCreateResponse.class).execute("/v1/cargoes-label/create", request);
    }

    @Override
    public V1CargoesLabelGetResponse cargoesLabelGet(V1CargoesLabelGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V1CargoesLabelGetResponse.class).execute("/v1/cargoes-label/get", request);
    }

    @Override
    public V1SupplyOrderCancelResponse supplyOrderCancel(V1SupplyOrderCancelRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderCancelResponse.class).execute("/v1/supply-order/cancel", request);
    }

    @Override
    public V1SupplyOrderCancelStatusResponse supplyOrderCancelStatus(V1SupplyOrderCancelStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderCancelStatusResponse.class).execute("/v1/supply-order/cancel/status", request);
    }

    @Override
    public V1SupplyOrderContentUpdateResponse supplyOrderContentUpdate(V1SupplyOrderContentUpdateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateResponse.class).execute("/v1/supply-order/content/update", request);
    }

    @Override
    public V1SupplyOrderContentUpdateStatusResponse supplyOrderContentUpdateStatus(V1SupplyOrderContentUpdateStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateStatusResponse.class).execute("/v1/supply-order/content/update/status", request);
    }

    @Override
    public V1SupplyOrderContentUpdateValidationResponse supplyOrderContentUpdateValidation(V1SupplyOrderContentUpdateValidationRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V1SupplyOrderContentUpdateValidationResponse.class).execute("/v1/supply-order/content/update/validation", request);
    }

    @Override
    public V2DraftSupplyCreateResponse draftSupplyCreate(V2DraftSupplyCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V2DraftSupplyCreateResponse.class).execute("/v2/draft/supply/create", request);
    }

    @Override
    public V2DraftSupplyCreateStatusResponse draftSupplyCreateStatus(V2DraftSupplyCreateStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V2DraftSupplyCreateStatusResponse.class).execute("/v2/draft/supply/create/status", request);
    }

    @Override
    public V1WarehouseFboSellerListResponse warehouseFboSellerList() throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbosupply.V1WarehouseFboSellerListResponse.class).execute("/v1/warehouse/fbo/seller/list", null);
    }

}
