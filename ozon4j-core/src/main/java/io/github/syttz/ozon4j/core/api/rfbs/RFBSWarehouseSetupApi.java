package io.github.syttz.ozon4j.core.api.rfbs;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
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
 * rFBSWarehouseSetup 相关接口（由 paths 生成）
 *
 * 共 7 个同步方法，失败抛 OzonErrorException。
 */
public interface RFBSWarehouseSetupApi {

    /**
     * Создать склад с методом доставки «Партнёры Ozon»
     *
     * POST /v1/warehouse/erfbs/aggregator/create
     */
    V1WarehouseERFBSAggregatorCreateResponse warehouseERFBSAggregatorCreate(V1WarehouseERFBSAggregatorCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Обновить склад
     *
     * POST /v1/warehouse/erfbs/update
     */
    V1WarehouseERFBSUpdateResponse warehouseERFBSUpdate(V1WarehouseERFBSUpdateRequest request) throws OzonErrorException, IOException;

    /**
     * Обновить метод доставки «Партнёры Ozon»
     *
     * POST /v1/warehouse/erfbs/aggregator/delivery-method/update
     */
    V1WarehouseERFBSAggregatorDeliveryMethodUpdateResponse warehouseERFBSAggregatorDeliveryMethodUpdate(V1WarehouseERFBSAggregatorDeliveryMethodUpdateRequest request) throws OzonErrorException, IOException;

    /**
     * Создать склад с методом доставки «Вы или сторонняя служба»
     *
     * POST /v1/warehouse/erfbs/non-integrated/create
     */
    V1WarehouseERFBSNonIntegratedCreateResponse warehouseERFBSNonIntegratedCreate(V1WarehouseERFBSNonIntegratedCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Обновить метод доставки «Вы или сторонняя служба»
     *
     * POST /v1/warehouse/erfbs/non-integrated/delivery-method/update
     */
    V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateResponse warehouseERFBSNonIntegratedDeliveryMethodUpdate(V1WarehouseERFBSNonIntegratedDeliveryMethodUpdateRequest request) throws OzonErrorException, IOException;

    /**
     * Поставить rFBS-склад на паузу
     *
     * POST /v1/warehouse/rfbs/pause
     */
    Warehousev1WarehouseRfbsPauseResponse warehouseRfbsPause(Warehousev1WarehouseRfbsPauseRequest request) throws OzonErrorException, IOException;

    /**
     * Снять rFBS-склад с паузы
     *
     * POST /v1/warehouse/rfbs/unpause
     */
    Warehousev1WarehouseRfbsUnpauseResponse warehouseRfbsUnpause(Warehousev1WarehouseRfbsUnpauseRequest request) throws OzonErrorException, IOException;

}
