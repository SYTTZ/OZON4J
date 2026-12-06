package io.github.syttz.ozon4j.core.api.fbotransport.impl;

import io.github.syttz.ozon4j.core.api.fbotransport.FBOTransportApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportByOrderCreateRequest;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportByOrderCreateResponse;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportByOrderStatusRequest;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportByOrderStatusResponse;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportCreateRequest;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportCreateResponse;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportStatusRequest;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportStatusResponse;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesSuppliesGetRequest;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesSuppliesGetResponse;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportActivateRequest;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportActivateResponse;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportActivateStatusRequest;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportActivateStatusResponse;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportBindRequest;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportBindResponse;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportBindStatusRequest;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportBindStatusResponse;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportCreateRequest;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportCreateResponse;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportCreateStatusRequest;
import io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportCreateStatusResponse;
import java.io.IOException;

/**
 * FBOTransportApi 的默认实现（OkHttp 异步）
 */
public class FBOTransportApiImpl implements FBOTransportApi {

    private final OzonHttpClient httpClient;

    public FBOTransportApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public Cargoesv1CargoesTransportActivateResponse cargoesTransportActivate(Cargoesv1CargoesTransportActivateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportActivateResponse.class).execute("/v1/cargoes/transport/activate", request);
    }

    @Override
    public Cargoesv1CargoesTransportActivateStatusResponse cargoesTransportActivateStatus(Cargoesv1CargoesTransportActivateStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportActivateStatusResponse.class).execute("/v1/cargoes/transport/activate/status", request);
    }

    @Override
    public Cargoesv1CargoesTransportCreateResponse cargoesTransportCreate(Cargoesv1CargoesTransportCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportCreateResponse.class).execute("/v1/cargoes/transport/create", request);
    }

    @Override
    public Cargoesv1CargoesTransportCreateStatusResponse cargoesTransportCreateStatus(Cargoesv1CargoesTransportCreateStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportCreateStatusResponse.class).execute("/v1/cargoes/transport/create/status", request);
    }

    @Override
    public Cargoesv1CargoesTransportBindResponse cargoesTransportBind(Cargoesv1CargoesTransportBindRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportBindResponse.class).execute("/v1/cargoes/transport/bind", request);
    }

    @Override
    public Cargoesv1CargoesTransportBindStatusResponse cargoesTransportBindStatus(Cargoesv1CargoesTransportBindStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesTransportBindStatusResponse.class).execute("/v1/cargoes/transport/bind/status", request);
    }

    @Override
    public Cargoesv1CargoesSuppliesGetResponse cargoesSuppliesGet(Cargoesv1CargoesSuppliesGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesSuppliesGetResponse.class).execute("/v1/cargoes/supplies/get", request);
    }

    @Override
    public Cargoesv1CargoesLabelTransportByOrderCreateResponse cargoesLabelTransportByOrderCreate(Cargoesv1CargoesLabelTransportByOrderCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportByOrderCreateResponse.class).execute("/v1/cargoes/label/transport-by-order/create", request);
    }

    @Override
    public Cargoesv1CargoesLabelTransportByOrderStatusResponse cargoesLabelTransportByOrderStatus(Cargoesv1CargoesLabelTransportByOrderStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportByOrderStatusResponse.class).execute("/v1/cargoes/label/transport-by-order/status", request);
    }

    @Override
    public Cargoesv1CargoesLabelTransportCreateResponse cargoesLabelTransportCreate(Cargoesv1CargoesLabelTransportCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportCreateResponse.class).execute("/v1/cargoes/label/transport/create", request);
    }

    @Override
    public Cargoesv1CargoesLabelTransportStatusResponse cargoesLabelTransportStatus(Cargoesv1CargoesLabelTransportStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbotransport.Cargoesv1CargoesLabelTransportStatusResponse.class).execute("/v1/cargoes/label/transport/status", request);
    }

}
