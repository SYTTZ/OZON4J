package com.syt.ozon4j.core.api.warehouseapi.impl;

import com.syt.ozon4j.core.api.warehouseapi.WarehouseAPIApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.warehouseapi.V1ArchiveWarehouseFBSRequest;
import com.syt.ozon4j.model.warehouseapi.V1ArchiveWarehouseFBSResponse;
import com.syt.ozon4j.model.warehouseapi.V1GetDeliveryMethodReturnSettingsV1Request;
import com.syt.ozon4j.model.warehouseapi.V1GetDeliveryMethodReturnSettingsV1Response;
import com.syt.ozon4j.model.warehouseapi.V1GetWarehouseFBSOperationStatusRequest;
import com.syt.ozon4j.model.warehouseapi.V1GetWarehouseFBSOperationStatusResponse;
import com.syt.ozon4j.model.warehouseapi.V1UnarchiveWarehouseFBSRequest;
import com.syt.ozon4j.model.warehouseapi.V1UnarchiveWarehouseFBSResponse;
import com.syt.ozon4j.model.warehouseapi.V1WarehouseInvalidProductsGetRequest;
import com.syt.ozon4j.model.warehouseapi.V1WarehouseInvalidProductsGetResponse;
import com.syt.ozon4j.model.warehouseapi.V1WarehouseListRequest;
import com.syt.ozon4j.model.warehouseapi.V1WarehouseWithInvalidProductsResponse;
import com.syt.ozon4j.model.warehouseapi.V2DeliveryMethodListV2Request;
import com.syt.ozon4j.model.warehouseapi.V2DeliveryMethodListV2Response;
import com.syt.ozon4j.model.warehouseapi.V2WarehouseListV2Request;
import com.syt.ozon4j.model.warehouseapi.V2WarehouseListV2Response;
import com.syt.ozon4j.model.warehouseapi.WarehouseDeliveryMethodListRequest;
import com.syt.ozon4j.model.warehouseapi.WarehouseDeliveryMethodListResponse;
import com.syt.ozon4j.model.warehouseapi.WarehouseWarehouseListResponse;
import java.io.IOException;

/**
 * WarehouseAPIApi 的默认实现（OkHttp 异步）
 */
public class WarehouseAPIApiImpl implements WarehouseAPIApi {

    private final OzonHttpClient httpClient;

    public WarehouseAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public WarehouseWarehouseListResponse warehouseList(V1WarehouseListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.warehouseapi.WarehouseWarehouseListResponse.class).execute("/v1/warehouse/list", request);
    }

    @Override
    public WarehouseDeliveryMethodListResponse deliveryMethodList(WarehouseDeliveryMethodListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.warehouseapi.WarehouseDeliveryMethodListResponse.class).execute("/v1/delivery-method/list", request);
    }

    @Override
    public V2DeliveryMethodListV2Response deliveryMethodListV2(V2DeliveryMethodListV2Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.warehouseapi.V2DeliveryMethodListV2Response.class).execute("/v2/delivery-method/list", request);
    }

    @Override
    public V1GetDeliveryMethodReturnSettingsV1Response getDeliveryMethodReturnSettingsV1(V1GetDeliveryMethodReturnSettingsV1Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.warehouseapi.V1GetDeliveryMethodReturnSettingsV1Response.class).execute("/v1/delivery-method/return/settings/get", request);
    }

    @Override
    public V2WarehouseListV2Response warehouseListV2(V2WarehouseListV2Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.warehouseapi.V2WarehouseListV2Response.class).execute("/v2/warehouse/list", request);
    }

    @Override
    public V1GetWarehouseFBSOperationStatusResponse getWarehouseFBSOperationStatus(V1GetWarehouseFBSOperationStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.warehouseapi.V1GetWarehouseFBSOperationStatusResponse.class).execute("/v1/warehouse/operation/status", request);
    }

    @Override
    public V1ArchiveWarehouseFBSResponse archiveWarehouseFBS(V1ArchiveWarehouseFBSRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.warehouseapi.V1ArchiveWarehouseFBSResponse.class).execute("/v1/warehouse/archive", request);
    }

    @Override
    public V1UnarchiveWarehouseFBSResponse unarchiveWarehouseFBS(V1UnarchiveWarehouseFBSRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.warehouseapi.V1UnarchiveWarehouseFBSResponse.class).execute("/v1/warehouse/unarchive", request);
    }

    @Override
    public V1WarehouseInvalidProductsGetResponse warehouseInvalidProductsGet(V1WarehouseInvalidProductsGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.warehouseapi.V1WarehouseInvalidProductsGetResponse.class).execute("/v1/warehouse/invalid-products/get", request);
    }

    @Override
    public V1WarehouseWithInvalidProductsResponse warehouseWithInvalidProducts() throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.warehouseapi.V1WarehouseWithInvalidProductsResponse.class).execute("/v1/warehouse/warehouses-with-invalid-products", null);
    }

}
