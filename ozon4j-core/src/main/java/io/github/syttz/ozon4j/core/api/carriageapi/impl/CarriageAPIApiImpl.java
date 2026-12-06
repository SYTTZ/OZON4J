package io.github.syttz.ozon4j.core.api.carriageapi.impl;

import io.github.syttz.ozon4j.core.api.carriageapi.CarriageAPIApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerApproveRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerApproveResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerCancelRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerCancelResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerCreateRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerCreateResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerDocumentGetRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerDocumentGetResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerFillRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerFillResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerGetRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerGetResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerLabelGetRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerLabelGetResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerListRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerListResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerPlaceIntoRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerPlaceIntoResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerRemoveFromRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerRemoveFromResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerRemovePostingsRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerRemovePostingsResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerStatusGetRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerStatusGetResponse;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerTaskInfoRequest;
import io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerTaskInfoResponse;
import java.io.IOException;

/**
 * CarriageAPIApi 的默认实现（OkHttp 异步）
 */
public class CarriageAPIApiImpl implements CarriageAPIApi {

    private final OzonHttpClient httpClient;

    public CarriageAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public Carriagev1CarriageContainerCreateResponse carriageContainerCreate(Carriagev1CarriageContainerCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerCreateResponse.class).execute("/v1/carriage/container/create", request);
    }

    @Override
    public Carriagev1CarriageContainerFillResponse carriageContainerFill(Carriagev1CarriageContainerFillRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerFillResponse.class).execute("/v1/carriage/container/fill", request);
    }

    @Override
    public Carriagev1CarriageContainerApproveResponse carriageContainerApprove(Carriagev1CarriageContainerApproveRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerApproveResponse.class).execute("/v1/carriage/container/approve", request);
    }

    @Override
    public Carriagev1CarriageContainerPlaceIntoResponse carriageContainerPlaceInto(Carriagev1CarriageContainerPlaceIntoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerPlaceIntoResponse.class).execute("/v1/carriage/container/place-into", request);
    }

    @Override
    public Carriagev1CarriageContainerRemovePostingsResponse carriageContainerRemovePostings(Carriagev1CarriageContainerRemovePostingsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerRemovePostingsResponse.class).execute("/v1/carriage/container/remove-postings", request);
    }

    @Override
    public Carriagev1CarriageContainerRemoveFromResponse carriageContainerRemoveFrom(Carriagev1CarriageContainerRemoveFromRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerRemoveFromResponse.class).execute("/v1/carriage/container/remove-from", request);
    }

    @Override
    public Carriagev1CarriageContainerCancelResponse carriageContainerCancel(Carriagev1CarriageContainerCancelRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerCancelResponse.class).execute("/v1/carriage/container/cancel", request);
    }

    @Override
    public Carriagev1CarriageContainerListResponse carriageContainerList(Carriagev1CarriageContainerListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerListResponse.class).execute("/v1/carriage/container/list", request);
    }

    @Override
    public Carriagev1CarriageContainerGetResponse carriageContainerGet(Carriagev1CarriageContainerGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerGetResponse.class).execute("/v1/carriage/container/get", request);
    }

    @Override
    public Carriagev1CarriageContainerStatusGetResponse carriageContainerStatusGet(Carriagev1CarriageContainerStatusGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerStatusGetResponse.class).execute("/v1/carriage/container/status/get", request);
    }

    @Override
    public Carriagev1CarriageContainerTaskInfoResponse carriageContainerTaskInfo(Carriagev1CarriageContainerTaskInfoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerTaskInfoResponse.class).execute("/v1/carriage/container/task/info", request);
    }

    @Override
    public Carriagev1CarriageContainerDocumentGetResponse carriageContainerDocumentGet(Carriagev1CarriageContainerDocumentGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerDocumentGetResponse.class).execute("/v1/carriage/container/document/get", request);
    }

    @Override
    public Carriagev1CarriageContainerLabelGetResponse carriageContainerLabelGet(Carriagev1CarriageContainerLabelGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.carriageapi.Carriagev1CarriageContainerLabelGetResponse.class).execute("/v1/carriage/container/label/get", request);
    }

}
