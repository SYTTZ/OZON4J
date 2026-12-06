package io.github.syttz.ozon4j.core.api.deliveryapi;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryCheckRequest;
import io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryCheckResponse;
import io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryCheckoutRequest;
import io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryCheckoutResponse;
import io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryMapRequest;
import io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryMapResponse;
import io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryPointInfoRequest;
import io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryPointInfoResponse;
import io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryPointListRequest;
import io.github.syttz.ozon4j.model.deliveryapi.V1DeliveryPointListResponse;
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
