package io.github.syttz.ozon4j.core.api.warehouseapi;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.warehouseapi.V1ArchiveWarehouseFBSRequest;
import io.github.syttz.ozon4j.model.warehouseapi.V1ArchiveWarehouseFBSResponse;
import io.github.syttz.ozon4j.model.warehouseapi.V1GetDeliveryMethodReturnSettingsV1Request;
import io.github.syttz.ozon4j.model.warehouseapi.V1GetDeliveryMethodReturnSettingsV1Response;
import io.github.syttz.ozon4j.model.warehouseapi.V1GetWarehouseFBSOperationStatusRequest;
import io.github.syttz.ozon4j.model.warehouseapi.V1GetWarehouseFBSOperationStatusResponse;
import io.github.syttz.ozon4j.model.warehouseapi.V1UnarchiveWarehouseFBSRequest;
import io.github.syttz.ozon4j.model.warehouseapi.V1UnarchiveWarehouseFBSResponse;
import io.github.syttz.ozon4j.model.warehouseapi.V1WarehouseInvalidProductsGetRequest;
import io.github.syttz.ozon4j.model.warehouseapi.V1WarehouseInvalidProductsGetResponse;
import io.github.syttz.ozon4j.model.warehouseapi.V1WarehouseListRequest;
import io.github.syttz.ozon4j.model.warehouseapi.V1WarehouseWithInvalidProductsResponse;
import io.github.syttz.ozon4j.model.warehouseapi.V2DeliveryMethodListV2Request;
import io.github.syttz.ozon4j.model.warehouseapi.V2DeliveryMethodListV2Response;
import io.github.syttz.ozon4j.model.warehouseapi.V2WarehouseListV2Request;
import io.github.syttz.ozon4j.model.warehouseapi.V2WarehouseListV2Response;
import io.github.syttz.ozon4j.model.warehouseapi.WarehouseDeliveryMethodListRequest;
import io.github.syttz.ozon4j.model.warehouseapi.WarehouseDeliveryMethodListResponse;
import io.github.syttz.ozon4j.model.warehouseapi.WarehouseWarehouseListResponse;
import java.io.IOException;

/**
 * WarehouseAPI 相关接口（由 paths 生成）
 *
 * 共 10 个同步方法，失败抛 OzonErrorException。
 */
public interface WarehouseAPIApi {

    /**
     * Список складов
     *
     * POST /v1/warehouse/list
     */
    WarehouseWarehouseListResponse warehouseList(V1WarehouseListRequest request) throws OzonErrorException, IOException;

    /**
     * Список методов доставки склада
     *
     * POST /v1/delivery-method/list
     */
    WarehouseDeliveryMethodListResponse deliveryMethodList(WarehouseDeliveryMethodListRequest request) throws OzonErrorException, IOException;

    /**
     * Список методов доставки realFBS-склада
     *
     * POST /v2/delivery-method/list
     */
    V2DeliveryMethodListV2Response deliveryMethodListV2(V2DeliveryMethodListV2Request request) throws OzonErrorException, IOException;

    /**
     * Получить информацию по возвратным настройкам rFBS и rFBS Express
     *
     * POST /v1/delivery-method/return/settings/get
     */
    V1GetDeliveryMethodReturnSettingsV1Response getDeliveryMethodReturnSettingsV1(V1GetDeliveryMethodReturnSettingsV1Request request) throws OzonErrorException, IOException;

    /**
     * Список складов
     *
     * POST /v2/warehouse/list
     */
    V2WarehouseListV2Response warehouseListV2(V2WarehouseListV2Request request) throws OzonErrorException, IOException;

    /**
     * Получить статус операции
     *
     * POST /v1/warehouse/operation/status
     */
    V1GetWarehouseFBSOperationStatusResponse getWarehouseFBSOperationStatus(V1GetWarehouseFBSOperationStatusRequest request) throws OzonErrorException, IOException;

    /**
     * Перенести склад в архив
     *
     * POST /v1/warehouse/archive
     */
    V1ArchiveWarehouseFBSResponse archiveWarehouseFBS(V1ArchiveWarehouseFBSRequest request) throws OzonErrorException, IOException;

    /**
     * Перенести склад из архива
     *
     * POST /v1/warehouse/unarchive
     */
    V1UnarchiveWarehouseFBSResponse unarchiveWarehouseFBS(V1UnarchiveWarehouseFBSRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список товаров с ограничениями по доставке
     *
     * POST /v1/warehouse/invalid-products/get
     */
    V1WarehouseInvalidProductsGetResponse warehouseInvalidProductsGet(V1WarehouseInvalidProductsGetRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список складов с ограниченными для доставки товарами
     *
     * POST /v1/warehouse/warehouses-with-invalid-products
     */
    V1WarehouseWithInvalidProductsResponse warehouseWithInvalidProducts() throws OzonErrorException, IOException;

}
