package io.github.syttz.ozon4j.core.api.fbosupply;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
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
 * FboSupplyRequest 相关接口（由 paths 生成）
 *
 * 共 27 个同步方法，失败抛 OzonErrorException。
 */
public interface FBOSupplyRequestApi {

    /**
     * 集团及其仓库的信息
     *
     * POST /v1/cluster/list
     */
    V1DraftClusterListResponse draftClusterList(V1DraftClusterListRequest request) throws OzonErrorException, IOException;

    /**
     * 获取有关宏区集群的信息
     *
     * POST /v2/cluster/list
     */
    V2DraftClusterListResponse draftClusterList2() throws OzonErrorException, IOException;

    /**
     * 寻找出货点
     *
     * POST /v1/warehouse/fbo/list
     */
    V1DraftGetWarehouseFboListResponse draftGetWarehouseFboList(V1DraftGetWarehouseFboListRequest request) throws OzonErrorException, IOException;

    /**
     * 创建交叉码定向的申请草案
     *
     * POST /v1/draft/crossdock/create
     */
    V1DraftCreateCommonResponse draftCrossdockCreate(V1DraftCrossdockCreateRequest request) throws OzonErrorException, IOException;

    /**
     * 建立直接交付的申请草案
     *
     * POST /v1/draft/direct/create
     */
    V1DraftCreateCommonResponse draftDirectCreate(V1DraftDirectCreateRequest request) throws OzonErrorException, IOException;

    /**
     * 创建几个集群的供应申请草案
     *
     * POST /v1/draft/multi-cluster/create
     */
    V1DraftCreateCommonResponse draftMultiClusterCreate(V1DraftMultiClusterCreateRequest request) throws OzonErrorException, IOException;

    /**
     * 获取有关供应申请的图表的信息
     *
     * POST /v2/draft/create/info
     */
    V2DraftCreateInfoResponse draftCreateInfo(V2DraftCreateInfoRequest request) throws OzonErrorException, IOException;

    /**
     * 获取可用的时机单
     *
     * POST /v2/draft/timeslot/info
     */
    V2DraftTimeslotInfoResponse draftTimeslotInfo(V2DraftTimeslotInfoRequest request) throws OzonErrorException, IOException;

    /**
     * 装载位置
     *
     * POST /v1/cargoes/create
     */
    V1CargoesCreateResponse cargoesCreate(V1CargoesCreateRequest request) throws OzonErrorException, IOException;

    /**
     * 获取有关安装货物位置的信息
     *
     * POST /v2/cargoes/create/info
     */
    V2CargoesCreateInfoV2Response cargoesCreateInfoV2(V2CargoesCreateInfoV2Request request) throws OzonErrorException, IOException;

    /**
     * 获取有关货物位置的信息
     *
     * POST /v1/cargoes/get
     */
    V1CargoesGetResponse cargoesGet(V1CargoesGetRequest request) throws OzonErrorException, IOException;

    /**
     * 获取有关货物位置的信息
     *
     * POST /v2/cargoes/get
     */
    Cargoesv2CargoesGetResponse cargoesGetV2(Cargoesv2CargoesGetRequest request) throws OzonErrorException, IOException;

    /**
     * 在交付申请中删除货物位置
     *
     * POST /v1/cargoes/delete
     */
    V1CargoesDeleteResponse cargoesDelete(V1CargoesDeleteRequest request) throws OzonErrorException, IOException;

    /**
     * 在交付申请中删除货物位和运输货物位
     *
     * POST /v2/cargoes/delete
     */
    Cargoesv2CargoesDeleteResponse cargoesDeleteV2(Cargoesv2CargoesDeleteRequest request) throws OzonErrorException, IOException;

    /**
     * 关于卸载位置的状态信息
     *
     * POST /v1/cargoes/delete/status
     */
    V1CargoesDeleteStatusResponse cargoesDeleteStatus(V1CargoesDeleteStatusRequest request) throws OzonErrorException, IOException;

    /**
     * 获取有关卸载货物和运输货物的状态的信息
     *
     * POST /v2/cargoes/delete/status
     */
    Cargoesv2CargoesDeleteStatusResponse cargoesDeleteStatusV2(Cargoesv2CargoesDeleteStatusRequest request) throws OzonErrorException, IOException;

    /**
     * 装载FBO的检查单
     *
     * POST /v1/cargoes/rules/get
     */
    V1CargoesRulesGetResponse cargoesRulesGet(V1CargoesRulesGetRequest request) throws OzonErrorException, IOException;

    /**
     * 生成货物位置标签
     *
     * POST /v1/cargoes-label/create
     */
    V1CargoesLabelCreateResponse cargoesLabelCreate(V1CargoesLabelCreateRequest request) throws OzonErrorException, IOException;

    /**
     * 获取货物位置标签识别符
     *
     * POST /v1/cargoes-label/get
     */
    V1CargoesLabelGetResponse cargoesLabelGet(V1CargoesLabelGetRequest request) throws OzonErrorException, IOException;

    /**
     * 取消供应申请
     *
     * POST /v1/supply-order/cancel
     */
    V1SupplyOrderCancelResponse supplyOrderCancel(V1SupplyOrderCancelRequest request) throws OzonErrorException, IOException;

    /**
     * 获得取消供应申请的状态
     *
     * POST /v1/supply-order/cancel/status
     */
    V1SupplyOrderCancelStatusResponse supplyOrderCancelStatus(V1SupplyOrderCancelStatusRequest request) throws OzonErrorException, IOException;

    /**
     * 编辑商品组成
     *
     * POST /v1/supply-order/content/update
     */
    V1SupplyOrderContentUpdateResponse supplyOrderContentUpdate(V1SupplyOrderContentUpdateRequest request) throws OzonErrorException, IOException;

    /**
     * 关于编辑商品组成的地位的信息
     *
     * POST /v1/supply-order/content/update/status
     */
    V1SupplyOrderContentUpdateStatusResponse supplyOrderContentUpdateStatus(V1SupplyOrderContentUpdateStatusRequest request) throws OzonErrorException, IOException;

    /**
     * 检查新商品组成
     *
     * POST /v1/supply-order/content/update/validation
     */
    V1SupplyOrderContentUpdateValidationResponse supplyOrderContentUpdateValidation(V1SupplyOrderContentUpdateValidationRequest request) throws OzonErrorException, IOException;

    /**
     * 根据图案制作供应申请
     *
     * POST /v2/draft/supply/create
     */
    V2DraftSupplyCreateResponse draftSupplyCreate(V2DraftSupplyCreateRequest request) throws OzonErrorException, IOException;

    /**
     * 获取有关创建供应申请的信息
     *
     * POST /v2/draft/supply/create/status
     */
    V2DraftSupplyCreateStatusResponse draftSupplyCreateStatus(V2DraftSupplyCreateStatusRequest request) throws OzonErrorException, IOException;

    /**
     * 获取卖家库存列表
     *
     * POST /v1/warehouse/fbo/seller/list
     */
    V1WarehouseFboSellerListResponse warehouseFboSellerList() throws OzonErrorException, IOException;

}
