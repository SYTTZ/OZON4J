package com.syt.ozon4j.core.api.orderapi;

import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.http.OzonHttpClients;
import com.syt.ozon4j.model.orderapi.Orderv1OrderCodeGetRequest;
import com.syt.ozon4j.model.orderapi.Orderv1OrderCodeGetResponse;
import com.syt.ozon4j.model.orderapi.V1OrderCancelCheckRequest;
import com.syt.ozon4j.model.orderapi.V1OrderCancelCheckResponse;
import com.syt.ozon4j.model.orderapi.V1OrderCancelRequest;
import com.syt.ozon4j.model.orderapi.V1OrderCancelResponse;
import com.syt.ozon4j.model.orderapi.V1OrderCancelStatusRequest;
import com.syt.ozon4j.model.orderapi.V1OrderCancelStatusResponse;
import com.syt.ozon4j.model.orderapi.V1OrderCreateRequest;
import com.syt.ozon4j.model.orderapi.V1OrderCreateResponse;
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
