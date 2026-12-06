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
     * Информация о кластерах и их складах
     *
     * POST /v1/cluster/list
     */
    V1DraftClusterListResponse draftClusterList(V1DraftClusterListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о макролокальных кластерах
     *
     * POST /v2/cluster/list
     */
    V2DraftClusterListResponse draftClusterList2() throws OzonErrorException, IOException;

    /**
     * Поиск точек для отгрузки поставки
     *
     * POST /v1/warehouse/fbo/list
     */
    V1DraftGetWarehouseFboListResponse draftGetWarehouseFboList(V1DraftGetWarehouseFboListRequest request) throws OzonErrorException, IOException;

    /**
     * Создать черновик заявки на поставку кросс-докингом
     *
     * POST /v1/draft/crossdock/create
     */
    V1DraftCreateCommonResponse draftCrossdockCreate(V1DraftCrossdockCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Создать черновик заявки на прямую поставку
     *
     * POST /v1/draft/direct/create
     */
    V1DraftCreateCommonResponse draftDirectCreate(V1DraftDirectCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Создать черновик заявки на поставку для нескольких кластеров
     *
     * POST /v1/draft/multi-cluster/create
     */
    V1DraftCreateCommonResponse draftMultiClusterCreate(V1DraftMultiClusterCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о черновике заявки на поставку
     *
     * POST /v2/draft/create/info
     */
    V2DraftCreateInfoResponse draftCreateInfo(V2DraftCreateInfoRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список доступных таймслотов
     *
     * POST /v2/draft/timeslot/info
     */
    V2DraftTimeslotInfoResponse draftTimeslotInfo(V2DraftTimeslotInfoRequest request) throws OzonErrorException, IOException;

    /**
     * Установка грузомест
     *
     * POST /v1/cargoes/create
     */
    V1CargoesCreateResponse cargoesCreate(V1CargoesCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию по установке грузомест
     *
     * POST /v2/cargoes/create/info
     */
    V2CargoesCreateInfoV2Response cargoesCreateInfoV2(V2CargoesCreateInfoV2Request request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о грузоместах
     *
     * POST /v1/cargoes/get
     */
    V1CargoesGetResponse cargoesGet(V1CargoesGetRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о грузоместах
     *
     * POST /v2/cargoes/get
     */
    Cargoesv2CargoesGetResponse cargoesGetV2(Cargoesv2CargoesGetRequest request) throws OzonErrorException, IOException;

    /**
     * Удалить грузоместо в заявке на поставку
     *
     * POST /v1/cargoes/delete
     */
    V1CargoesDeleteResponse cargoesDelete(V1CargoesDeleteRequest request) throws OzonErrorException, IOException;

    /**
     * Удалить грузоместа и транспортные грузоместа в заявке на поставку
     *
     * POST /v2/cargoes/delete
     */
    Cargoesv2CargoesDeleteResponse cargoesDeleteV2(Cargoesv2CargoesDeleteRequest request) throws OzonErrorException, IOException;

    /**
     * Информация о статусе удаления грузоместа
     *
     * POST /v1/cargoes/delete/status
     */
    V1CargoesDeleteStatusResponse cargoesDeleteStatus(V1CargoesDeleteStatusRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о статусе удаления грузомест и транспортных грузомест
     *
     * POST /v2/cargoes/delete/status
     */
    Cargoesv2CargoesDeleteStatusResponse cargoesDeleteStatusV2(Cargoesv2CargoesDeleteStatusRequest request) throws OzonErrorException, IOException;

    /**
     * Чек-лист по установке грузомест FBO
     *
     * POST /v1/cargoes/rules/get
     */
    V1CargoesRulesGetResponse cargoesRulesGet(V1CargoesRulesGetRequest request) throws OzonErrorException, IOException;

    /**
     * Сгенерировать этикетки для грузомест
     *
     * POST /v1/cargoes-label/create
     */
    V1CargoesLabelCreateResponse cargoesLabelCreate(V1CargoesLabelCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Получить идентификатор этикетки для грузомест
     *
     * POST /v1/cargoes-label/get
     */
    V1CargoesLabelGetResponse cargoesLabelGet(V1CargoesLabelGetRequest request) throws OzonErrorException, IOException;

    /**
     * Отменить заявку на поставку
     *
     * POST /v1/supply-order/cancel
     */
    V1SupplyOrderCancelResponse supplyOrderCancel(V1SupplyOrderCancelRequest request) throws OzonErrorException, IOException;

    /**
     * Получить статус отмены заявки на поставку
     *
     * POST /v1/supply-order/cancel/status
     */
    V1SupplyOrderCancelStatusResponse supplyOrderCancelStatus(V1SupplyOrderCancelStatusRequest request) throws OzonErrorException, IOException;

    /**
     * Редактирование товарного состава
     *
     * POST /v1/supply-order/content/update
     */
    V1SupplyOrderContentUpdateResponse supplyOrderContentUpdate(V1SupplyOrderContentUpdateRequest request) throws OzonErrorException, IOException;

    /**
     * Информация о статусе редактирования товарного состава
     *
     * POST /v1/supply-order/content/update/status
     */
    V1SupplyOrderContentUpdateStatusResponse supplyOrderContentUpdateStatus(V1SupplyOrderContentUpdateStatusRequest request) throws OzonErrorException, IOException;

    /**
     * Проверить новый товарный состав
     *
     * POST /v1/supply-order/content/update/validation
     */
    V1SupplyOrderContentUpdateValidationResponse supplyOrderContentUpdateValidation(V1SupplyOrderContentUpdateValidationRequest request) throws OzonErrorException, IOException;

    /**
     * Создать заявку на поставку по черновику
     *
     * POST /v2/draft/supply/create
     */
    V2DraftSupplyCreateResponse draftSupplyCreate(V2DraftSupplyCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о создании заявки на поставку
     *
     * POST /v2/draft/supply/create/status
     */
    V2DraftSupplyCreateStatusResponse draftSupplyCreateStatus(V2DraftSupplyCreateStatusRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список складов продавца
     *
     * POST /v1/warehouse/fbo/seller/list
     */
    V1WarehouseFboSellerListResponse warehouseFboSellerList() throws OzonErrorException, IOException;

}
