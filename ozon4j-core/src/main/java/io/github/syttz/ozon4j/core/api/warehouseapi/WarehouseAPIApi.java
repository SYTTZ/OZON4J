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
     * 仓库列表
     *
     * POST /v1/warehouse/list
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：已被 /v2/warehouse/list 取代。
     *
     * @deprecated 已被 /v2/warehouse/list 取代，该接口在服务端已返回 404，请改用替代版本。
     */
    WarehouseWarehouseListResponse warehouseList(V1WarehouseListRequest request) throws OzonErrorException, IOException;

    /**
     * 仓库运送方法列表
     *
     * POST /v1/delivery-method/list
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：已被 /v2/delivery-method/list 取代。
     *
     * @deprecated 已被 /v2/delivery-method/list 取代，该接口在服务端已返回 404，请改用替代版本。
     */
    WarehouseDeliveryMethodListResponse deliveryMethodList(WarehouseDeliveryMethodListRequest request) throws OzonErrorException, IOException;

    /**
     * realFBS仓库的交付方式列表
     *
     * POST /v2/delivery-method/list
     */
    V2DeliveryMethodListV2Response deliveryMethodListV2(V2DeliveryMethodListV2Request request) throws OzonErrorException, IOException;

    /**
     * 获取 rFBS 和 rFBS Express 返回设置信息
     *
     * POST /v1/delivery-method/return/settings/get
     */
    V1GetDeliveryMethodReturnSettingsV1Response getDeliveryMethodReturnSettingsV1(V1GetDeliveryMethodReturnSettingsV1Request request) throws OzonErrorException, IOException;

    /**
     * 仓库列表
     *
     * POST /v2/warehouse/list
     */
    V2WarehouseListV2Response warehouseListV2(V2WarehouseListV2Request request) throws OzonErrorException, IOException;

    /**
     * 获取操作状态
     *
     * POST /v1/warehouse/operation/status
     */
    V1GetWarehouseFBSOperationStatusResponse getWarehouseFBSOperationStatus(V1GetWarehouseFBSOperationStatusRequest request) throws OzonErrorException, IOException;

    /**
     * 将仓库转移到档案库
     *
     * POST /v1/warehouse/archive
     */
    V1ArchiveWarehouseFBSResponse archiveWarehouseFBS(V1ArchiveWarehouseFBSRequest request) throws OzonErrorException, IOException;

    /**
     * 将仓库从档案中移动
     *
     * POST /v1/warehouse/unarchive
     */
    V1UnarchiveWarehouseFBSResponse unarchiveWarehouseFBS(V1UnarchiveWarehouseFBSRequest request) throws OzonErrorException, IOException;

    /**
     * 获取货物出货限制的清单
     *
     * POST /v1/warehouse/invalid-products/get
     */
    V1WarehouseInvalidProductsGetResponse warehouseInvalidProductsGet(V1WarehouseInvalidProductsGetRequest request) throws OzonErrorException, IOException;

    /**
     * 获取货物运输有限的仓仓库名称单
     *
     * POST /v1/warehouse/warehouses-with-invalid-products
     */
    V1WarehouseWithInvalidProductsResponse warehouseWithInvalidProducts() throws OzonErrorException, IOException;

}
