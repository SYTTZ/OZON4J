package io.github.syttz.ozon4j.core.api.orderapi;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.orderapi.Orderv1OrderCodeGetRequest;
import io.github.syttz.ozon4j.model.orderapi.Orderv1OrderCodeGetResponse;
import io.github.syttz.ozon4j.model.orderapi.V1OrderCancelCheckRequest;
import io.github.syttz.ozon4j.model.orderapi.V1OrderCancelCheckResponse;
import io.github.syttz.ozon4j.model.orderapi.V1OrderCancelRequest;
import io.github.syttz.ozon4j.model.orderapi.V1OrderCancelResponse;
import io.github.syttz.ozon4j.model.orderapi.V1OrderCancelStatusRequest;
import io.github.syttz.ozon4j.model.orderapi.V1OrderCancelStatusResponse;
import io.github.syttz.ozon4j.model.orderapi.V1OrderCreateRequest;
import io.github.syttz.ozon4j.model.orderapi.V1OrderCreateResponse;
import java.io.IOException;

/**
 * OrderAPI 相关接口（由 paths 生成）
 *
 * 共 5 个同步方法，失败抛 OzonErrorException。
 */
public interface OrderAPIApi {

    /**
     * Отменить заказ
     *
     * POST /v1/order/cancel
     */
    V1OrderCancelResponse orderCancel(V1OrderCancelRequest request) throws OzonErrorException, IOException;

    /**
     * Проверить возможность отмены заказа
     *
     * POST /v1/order/cancel/check
     */
    V1OrderCancelCheckResponse orderCancelCheck(V1OrderCancelCheckRequest request) throws OzonErrorException, IOException;

    /**
     * Получить статус отмены заказа
     *
     * POST /v1/order/cancel/status
     */
    V1OrderCancelStatusResponse orderCancelStatus(V1OrderCancelStatusRequest request) throws OzonErrorException, IOException;

    /**
     * Создать заказ
     *
     * POST /v2/order/create
     */
    V1OrderCreateResponse orderCreate(V1OrderCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Получить код выдачи заказа
     *
     * POST /v1/order/code/get
     */
    Orderv1OrderCodeGetResponse orderCodeGet(Orderv1OrderCodeGetRequest request) throws OzonErrorException, IOException;

}
