package io.github.syttz.ozon4j.core.api.polygonapi;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.polygonapi.Polygonv1Empty;
import io.github.syttz.ozon4j.model.polygonapi.Polygonv1PolygonBindRequest;
import io.github.syttz.ozon4j.model.polygonapi.Polygonv1PolygonCreateRequest;
import io.github.syttz.ozon4j.model.polygonapi.Polygonv1PolygonCreateResponse;
import io.github.syttz.ozon4j.model.polygonapi.V1PolygonDeleteRequest;
import io.github.syttz.ozon4j.model.polygonapi.V1PolygonListRequest;
import io.github.syttz.ozon4j.model.polygonapi.V1PolygonListResponse;
import io.github.syttz.ozon4j.model.polygonapi.V1PolygonTimeCoordinatesUpdateRequest;
import io.github.syttz.ozon4j.model.polygonapi.V1PolygonTimeSetRequest;
import io.github.syttz.ozon4j.model.polygonapi.V2PolygonBindRequest;
import java.io.IOException;

/**
 * PolygonAPI 相关接口（由 paths 生成）
 *
 * 共 7 个同步方法，失败抛 OzonErrorException。
 */
public interface PolygonAPIApi {

    /**
     * Создайте полигон доставки
     *
     * POST /v1/polygon/create
     */
    Polygonv1PolygonCreateResponse createPolygon(Polygonv1PolygonCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Свяжите метод доставки с полигоном доставки
     *
     * POST /v1/polygon/bind
     */
    Polygonv1Empty bindPolygon(Polygonv1PolygonBindRequest request) throws OzonErrorException, IOException;

    /**
     * Связать метод доставки с полигоном
     *
     * POST /v2/polygon/bind
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty polygonBind(V2PolygonBindRequest request) throws OzonErrorException, IOException;

    /**
     * Удалить полигон из области доставки
     *
     * POST /v1/polygon/delete
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty polygonDelete(V1PolygonDeleteRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список установленных полигонов на метод доставки
     *
     * POST /v1/polygon/list
     */
    V1PolygonListResponse polygonList(V1PolygonListRequest request) throws OzonErrorException, IOException;

    /**
     * Обновить координаты полигона доставки
     *
     * POST /v1/polygon/time/coordinates/update
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty polygonTimeCoordinatesUpdate(V1PolygonTimeCoordinatesUpdateRequest request) throws OzonErrorException, IOException;

    /**
     * Установить новое время доставки в полигоне
     *
     * POST /v1/polygon/time/set
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty polygonTimeSet(V1PolygonTimeSetRequest request) throws OzonErrorException, IOException;

}
