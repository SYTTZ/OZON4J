package com.syt.ozon4j.core.api.deliveryapi;

import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.http.OzonHttpClients;
import com.syt.ozon4j.model.deliveryapi.V1DeliveryCheckRequest;
import com.syt.ozon4j.model.deliveryapi.V1DeliveryCheckResponse;
import com.syt.ozon4j.model.deliveryapi.V1DeliveryCheckoutRequest;
import com.syt.ozon4j.model.deliveryapi.V1DeliveryCheckoutResponse;
import com.syt.ozon4j.model.deliveryapi.V1DeliveryMapRequest;
import com.syt.ozon4j.model.deliveryapi.V1DeliveryMapResponse;
import com.syt.ozon4j.model.deliveryapi.V1DeliveryPointInfoRequest;
import com.syt.ozon4j.model.deliveryapi.V1DeliveryPointInfoResponse;
import com.syt.ozon4j.model.deliveryapi.V1DeliveryPointListRequest;
import com.syt.ozon4j.model.deliveryapi.V1DeliveryPointListResponse;
import java.io.IOException;

/**
 * DeliveryAPI 相关接口（由 paths 生成）
 *
 * 共 5 个同步方法，失败抛 OzonErrorException。
 */
public interface DeliveryAPIApi {

    /**
     * Проверить доступность доставки для покупателя
     *
     * POST /v1/delivery/check
     */
    V1DeliveryCheckResponse deliveryCheck(V1DeliveryCheckRequest request) throws OzonErrorException, IOException;

    /**
     * Получить доступные варианты доставки
     *
     * POST /v2/delivery/checkout
     */
    V1DeliveryCheckoutResponse deliveryCheckout(V1DeliveryCheckoutRequest request) throws OzonErrorException, IOException;

    /**
     * Отрисовать точки на карте
     *
     * POST /v1/delivery/map
     */
    V1DeliveryMapResponse deliveryMap(V1DeliveryMapRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о точке самовывоза
     *
     * POST /v1/delivery/point/info
     */
    V1DeliveryPointInfoResponse deliveryPointInfo(V1DeliveryPointInfoRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список точек самовывоза
     *
     * POST /v1/delivery/point/list
     */
    V1DeliveryPointListResponse deliveryPointList(V1DeliveryPointListRequest request) throws OzonErrorException, IOException;

}
