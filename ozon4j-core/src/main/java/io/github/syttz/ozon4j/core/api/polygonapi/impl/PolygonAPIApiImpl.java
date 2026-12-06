package io.github.syttz.ozon4j.core.api.polygonapi.impl;

import io.github.syttz.ozon4j.core.api.polygonapi.PolygonAPIApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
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
 * PolygonAPIApi 的默认实现（OkHttp 异步）
 */
public class PolygonAPIApiImpl implements PolygonAPIApi {

    private final OzonHttpClient httpClient;

    public PolygonAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public Polygonv1PolygonCreateResponse createPolygon(Polygonv1PolygonCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.polygonapi.Polygonv1PolygonCreateResponse.class).execute("/v1/polygon/create", request);
    }

    @Override
    public Polygonv1Empty bindPolygon(Polygonv1PolygonBindRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.polygonapi.Polygonv1Empty.class).execute("/v1/polygon/bind", request);
    }

    @Override
    public OzonHttpClient.Empty polygonBind(V2PolygonBindRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v2/polygon/bind", request);
    }

    @Override
    public OzonHttpClient.Empty polygonDelete(V1PolygonDeleteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/polygon/delete", request);
    }

    @Override
    public V1PolygonListResponse polygonList(V1PolygonListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.polygonapi.V1PolygonListResponse.class).execute("/v1/polygon/list", request);
    }

    @Override
    public OzonHttpClient.Empty polygonTimeCoordinatesUpdate(V1PolygonTimeCoordinatesUpdateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/polygon/time/coordinates/update", request);
    }

    @Override
    public OzonHttpClient.Empty polygonTimeSet(V1PolygonTimeSetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/polygon/time/set", request);
    }

}
