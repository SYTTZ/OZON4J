package com.syt.ozon4j.core.api.draftdirect.impl;

import com.syt.ozon4j.core.api.draftdirect.DraftDirectFBPApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectCreateRequest;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectCreateResponse;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectDeleteRequest;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectDeleteResponse;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectGetTimeslotRequest;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectGetTimeslotResponse;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectProductValidateRequest;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectProductValidateResponse;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectRegistrateRequest;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectRegistrateResponse;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectSellerDlvCreateRequest;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectSellerDlvCreateResponse;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectSellerDlvEditRequest;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectSellerDlvEditResponse;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectTimeslotEditRequest;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectTimeslotEditResponse;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectTplDlvCreateRequest;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectTplDlvCreateResponse;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectTplDlvEditRequest;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectTplDlvEditResponse;
import java.io.IOException;

/**
 * DraftDirectFBPApi 的默认实现（OkHttp 异步）
 */
public class DraftDirectFBPApiImpl implements DraftDirectFBPApi {

    private final OzonHttpClient httpClient;

    public DraftDirectFBPApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1FbpDraftDirectSellerDlvCreateResponse fbpDraftDirectSellerDlvCreate(V1FbpDraftDirectSellerDlvCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectSellerDlvCreateResponse.class).execute("/v1/fbp/draft/direct/seller-dlv/create", request);
    }

    @Override
    public V1FbpDraftDirectSellerDlvEditResponse fbpDraftDirectSellerDlvEdit(V1FbpDraftDirectSellerDlvEditRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectSellerDlvEditResponse.class).execute("/v1/fbp/draft/direct/seller-dlv/edit", request);
    }

    @Override
    public V1FbpDraftDirectTimeslotEditResponse fbpDraftDirectTimeslotEdit(V1FbpDraftDirectTimeslotEditRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectTimeslotEditResponse.class).execute("/v1/fbp/draft/direct/timeslot/edit", request);
    }

    @Override
    public V1FbpDraftDirectGetTimeslotResponse fbpDraftDirectGetTimeslot(V1FbpDraftDirectGetTimeslotRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectGetTimeslotResponse.class).execute("/v1/fbp/draft/direct/timeslot/get", request);
    }

    @Override
    public V1FbpDraftDirectCreateResponse fbpDraftDirectCreate(V1FbpDraftDirectCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectCreateResponse.class).execute("/v1/fbp/draft/direct/create", request);
    }

    @Override
    public V1FbpDraftDirectDeleteResponse fbpDraftDirectDelete(V1FbpDraftDirectDeleteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectDeleteResponse.class).execute("/v1/fbp/draft/direct/delete", request);
    }

    @Override
    public V1FbpDraftDirectProductValidateResponse fbpDraftDirectProductValidate(V1FbpDraftDirectProductValidateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectProductValidateResponse.class).execute("/v1/fbp/draft/direct/product/validate", request);
    }

    @Override
    public V1FbpDraftDirectRegistrateResponse fbpDraftDirectRegistrate(V1FbpDraftDirectRegistrateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectRegistrateResponse.class).execute("/v1/fbp/draft/direct/registrate", request);
    }

    @Override
    public V1FbpDraftDirectTplDlvCreateResponse fbpDraftDirectTplDlvCreate(V1FbpDraftDirectTplDlvCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectTplDlvCreateResponse.class).execute("/v1/fbp/draft/direct/tpl-dlv/create", request);
    }

    @Override
    public V1FbpDraftDirectTplDlvEditResponse fbpDraftDirectTplDlvEdit(V1FbpDraftDirectTplDlvEditRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectTplDlvEditResponse.class).execute("/v1/fbp/draft/direct/tpl-dlv/edit", request);
    }

}
