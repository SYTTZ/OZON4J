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
     * 建立一个送货场
     *
     * POST /v1/polygon/create
     */
    Polygonv1PolygonCreateResponse createPolygon(Polygonv1PolygonCreateRequest request) throws OzonErrorException, IOException;

    /**
     * 联系送货方式与送货场
     *
     * POST /v1/polygon/bind
     */
    Polygonv1Empty bindPolygon(Polygonv1PolygonBindRequest request) throws OzonErrorException, IOException;

    /**
     * 将运输方式与试验场联系起来
     *
     * POST /v2/polygon/bind
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty polygonBind(V2PolygonBindRequest request) throws OzonErrorException, IOException;

    /**
     * 从运输区删除试验场
     *
     * POST /v1/polygon/delete
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty polygonDelete(V1PolygonDeleteRequest request) throws OzonErrorException, IOException;

    /**
     * 获取出货方式的已设置的试验场名单
     *
     * POST /v1/polygon/list
     */
    V1PolygonListResponse polygonList(V1PolygonListRequest request) throws OzonErrorException, IOException;

    /**
     * 更新送货场的坐标
     *
     * POST /v1/polygon/time/coordinates/update
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty polygonTimeCoordinatesUpdate(V1PolygonTimeCoordinatesUpdateRequest request) throws OzonErrorException, IOException;

    /**
     * 设定新时间在试验室送货
     *
     * POST /v1/polygon/time/set
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty polygonTimeSet(V1PolygonTimeSetRequest request) throws OzonErrorException, IOException;

}
