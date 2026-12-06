package io.github.syttz.ozon4j.core.api.pass.impl;

import io.github.syttz.ozon4j.core.api.pass.PassApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassCreateRequest;
import io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassCreateResponse;
import io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassDeleteRequest;
import io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassListRequest;
import io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassListResponse;
import io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassUpdateRequest;
import io.github.syttz.ozon4j.model.pass.SellerSellerAPIArrivalPassCreateRequest;
import io.github.syttz.ozon4j.model.pass.SellerSellerAPIArrivalPassCreateResponse;
import io.github.syttz.ozon4j.model.pass.SellerSellerAPIArrivalPassDeleteRequest;
import io.github.syttz.ozon4j.model.pass.SellerSellerAPIArrivalPassUpdateRequest;
import java.io.IOException;

/**
 * PassApi 的默认实现（OkHttp 异步）
 */
public class PassApiImpl implements PassApi {

    private final OzonHttpClient httpClient;

    public PassApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public ArrivalpassArrivalPassListResponse passList(ArrivalpassArrivalPassListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassListResponse.class).execute("/v1/pass/list", request);
    }

    @Override
    public SellerSellerAPIArrivalPassCreateResponse carriagePassCreate(SellerSellerAPIArrivalPassCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.pass.SellerSellerAPIArrivalPassCreateResponse.class).execute("/v1/carriage/pass/create", request);
    }

    @Override
    public OzonHttpClient.Empty carriagePassUpdate(SellerSellerAPIArrivalPassUpdateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/carriage/pass/update", request);
    }

    @Override
    public OzonHttpClient.Empty carriagePassDelete(SellerSellerAPIArrivalPassDeleteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/carriage/pass/delete", request);
    }

    @Override
    public ArrivalpassArrivalPassCreateResponse returnPassCreate(ArrivalpassArrivalPassCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.pass.ArrivalpassArrivalPassCreateResponse.class).execute("/v1/return/pass/create", request);
    }

    @Override
    public OzonHttpClient.Empty returnPassUpdate(ArrivalpassArrivalPassUpdateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/return/pass/update", request);
    }

    @Override
    public OzonHttpClient.Empty returnPassDelete(ArrivalpassArrivalPassDeleteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/return/pass/delete", request);
    }

}
