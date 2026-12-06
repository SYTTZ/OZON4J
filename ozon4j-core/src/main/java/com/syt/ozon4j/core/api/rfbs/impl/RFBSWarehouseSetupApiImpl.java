package com.syt.ozon4j.core.api.rfbs.impl;

import com.syt.ozon4j.core.api.rfbs.RFBSWarehouseSetupApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorCreateRequest;
import com.syt.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorCreateResponse;
import com.syt.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorDeliveryMethodUpdateRequest;
import com.syt.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorDeliveryMethodUpdateResponse;
import com.syt.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedCreateRequest;
import com.syt.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedCreateResponse;
import com.syt.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequest;
import com.syt.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateResponse;
import com.syt.ozon4j.model.rfbs.V1WarehouseERFBSUpdateRequest;
import com.syt.ozon4j.model.rfbs.V1WarehouseERFBSUpdateResponse;
import com.syt.ozon4j.model.rfbs.Warehousev1WarehouseRfbsPauseRequest;
import com.syt.ozon4j.model.rfbs.Warehousev1WarehouseRfbsPauseResponse;
import com.syt.ozon4j.model.rfbs.Warehousev1WarehouseRfbsUnpauseRequest;
import com.syt.ozon4j.model.rfbs.Warehousev1WarehouseRfbsUnpauseResponse;
import java.io.IOException;

/**
 * RFBSWarehouseSetupApi 的默认实现（OkHttp 异步）
 */
public class RFBSWarehouseSetupApiImpl implements RFBSWarehouseSetupApi {

    private final OzonHttpClient httpClient;

    public RFBSWarehouseSetupApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1WarehouseERFBSAggregatorCreateResponse warehouseERFBSAggregatorCreate(V1WarehouseERFBSAggregatorCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorCreateResponse.class).execute("/v1/warehouse/erfbs/aggregator/create", request);
    }

    @Override
    public V1WarehouseERFBSUpdateResponse warehouseERFBSUpdate(V1WarehouseERFBSUpdateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.rfbs.V1WarehouseERFBSUpdateResponse.class).execute("/v1/warehouse/erfbs/update", request);
    }

    @Override
    public V1WarehouseERFBSAggregatorDeliveryMethodUpdateResponse warehouseERFBSAggregatorDeliveryMethodUpdate(V1WarehouseERFBSAggregatorDeliveryMethodUpdateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorDeliveryMethodUpdateResponse.class).execute("/v1/warehouse/erfbs/aggregator/delivery-method/update", request);
    }

    @Override
    public V1WarehouseERFBSNonIntegratedCreateResponse warehouseERFBSNonIntegratedCreate(V1WarehouseERFBSNonIntegratedCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedCreateResponse.class).execute("/v1/warehouse/erfbs/non-integrated/create", request);
    }

    @Override
    public V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateResponse warehouseERFBSNonIntegratedDeliveryMethodUpdate(V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateResponse.class).execute("/v1/warehouse/erfbs/non-integrated/delivery-method/update", request);
    }

    @Override
    public Warehousev1WarehouseRfbsPauseResponse warehouseRfbsPause(Warehousev1WarehouseRfbsPauseRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.rfbs.Warehousev1WarehouseRfbsPauseResponse.class).execute("/v1/warehouse/rfbs/pause", request);
    }

    @Override
    public Warehousev1WarehouseRfbsUnpauseResponse warehouseRfbsUnpause(Warehousev1WarehouseRfbsUnpauseRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.rfbs.Warehousev1WarehouseRfbsUnpauseResponse.class).execute("/v1/warehouse/rfbs/unpause", request);
    }

}
