package io.github.syttz.ozon4j.core.api.rfbs.impl;

import io.github.syttz.ozon4j.core.api.rfbs.RFBSWarehouseSetupApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorCreateRequest;
import io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorCreateResponse;
import io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorDeliveryMethodUpdateRequest;
import io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorDeliveryMethodUpdateResponse;
import io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedCreateRequest;
import io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedCreateResponse;
import io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequest;
import io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateResponse;
import io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSUpdateRequest;
import io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSUpdateResponse;
import io.github.syttz.ozon4j.model.rfbs.Warehousev1WarehouseRfbsPauseRequest;
import io.github.syttz.ozon4j.model.rfbs.Warehousev1WarehouseRfbsPauseResponse;
import io.github.syttz.ozon4j.model.rfbs.Warehousev1WarehouseRfbsUnpauseRequest;
import io.github.syttz.ozon4j.model.rfbs.Warehousev1WarehouseRfbsUnpauseResponse;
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
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1WarehouseERFBSAggregatorCreateResponse warehouseERFBSAggregatorCreate(V1WarehouseERFBSAggregatorCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorCreateResponse.class).execute("/v1/warehouse/erfbs/aggregator/create", request);
    }

    @Override
    public V1WarehouseERFBSUpdateResponse warehouseERFBSUpdate(V1WarehouseERFBSUpdateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSUpdateResponse.class).execute("/v1/warehouse/erfbs/update", request);
    }

    @Override
    public V1WarehouseERFBSAggregatorDeliveryMethodUpdateResponse warehouseERFBSAggregatorDeliveryMethodUpdate(V1WarehouseERFBSAggregatorDeliveryMethodUpdateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSAggregatorDeliveryMethodUpdateResponse.class).execute("/v1/warehouse/erfbs/aggregator/delivery-method/update", request);
    }

    @Override
    public V1WarehouseERFBSNonIntegratedCreateResponse warehouseERFBSNonIntegratedCreate(V1WarehouseERFBSNonIntegratedCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedCreateResponse.class).execute("/v1/warehouse/erfbs/non-integrated/create", request);
    }

    @Override
    public V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateResponse warehouseERFBSNonIntegratedDeliveryMethodUpdate(V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.rfbs.V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateResponse.class).execute("/v1/warehouse/erfbs/non-integrated/delivery-method/update", request);
    }

    @Override
    public Warehousev1WarehouseRfbsPauseResponse warehouseRfbsPause(Warehousev1WarehouseRfbsPauseRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.rfbs.Warehousev1WarehouseRfbsPauseResponse.class).execute("/v1/warehouse/rfbs/pause", request);
    }

    @Override
    public Warehousev1WarehouseRfbsUnpauseResponse warehouseRfbsUnpause(Warehousev1WarehouseRfbsUnpauseRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.rfbs.Warehousev1WarehouseRfbsUnpauseResponse.class).execute("/v1/warehouse/rfbs/unpause", request);
    }

}
