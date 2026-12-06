package io.github.syttz.ozon4j.core.api.fbowarehouse;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.fbowarehouse.V1WarehouseOZONListRequest;
import io.github.syttz.ozon4j.model.fbowarehouse.V1WarehouseOZONListResponse;
import java.io.IOException;

/**
 * FBOWarehouse 相关接口（由 paths 生成）
 *
 * 共 1 个同步方法，失败抛 OzonErrorException。
 */
public interface FBOWarehouseApi {

    /**
     * Получить список складов Ozon
     *
     * POST /v1/warehouse/ozon/list
     */
    V1WarehouseOZONListResponse warehouseOZONList(V1WarehouseOZONListRequest request) throws OzonErrorException, IOException;

}
