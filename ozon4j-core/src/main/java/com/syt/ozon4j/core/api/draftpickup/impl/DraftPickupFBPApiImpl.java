package com.syt.ozon4j.core.api.draftpickup.impl;

import com.syt.ozon4j.core.api.draftpickup.DraftPickupFBPApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.draftpickup.V1FbpDraftPickUpDeleteRequest;
import com.syt.ozon4j.model.draftpickup.V1FbpDraftPickUpDeleteResponse;
import com.syt.ozon4j.model.draftpickup.V1FbpDraftPickUpProductValidateRequest;
import com.syt.ozon4j.model.draftpickup.V1FbpDraftPickUpProductValidateResponse;
import com.syt.ozon4j.model.draftpickup.V1FbpDraftPickUpRegistrateRequest;
import com.syt.ozon4j.model.draftpickup.V1FbpDraftPickUpRegistrateResponse;
import com.syt.ozon4j.model.draftpickup.V1FbpDraftPickupCreateRequest;
import com.syt.ozon4j.model.draftpickup.V1FbpDraftPickupCreateResponse;
import com.syt.ozon4j.model.draftpickup.V1FbpDraftPickupDlvEditRequest;
import com.syt.ozon4j.model.draftpickup.V1FbpDraftPickupDlvEditResponse;
import java.io.IOException;

/**
 * DraftPickupFBPApi 的默认实现（OkHttp 异步）
 */
public class DraftPickupFBPApiImpl implements DraftPickupFBPApi {

    private final OzonHttpClient httpClient;

    public DraftPickupFBPApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1FbpDraftPickupCreateResponse fbpDraftPickupCreate(V1FbpDraftPickupCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftpickup.V1FbpDraftPickupCreateResponse.class).execute("/v1/fbp/draft/pick-up/create", request);
    }

    @Override
    public V1FbpDraftPickUpDeleteResponse fbpDraftPickUpDelete(V1FbpDraftPickUpDeleteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftpickup.V1FbpDraftPickUpDeleteResponse.class).execute("/v1/fbp/draft/pick-up/delete", request);
    }

    @Override
    public V1FbpDraftPickupDlvEditResponse fbpDraftPickupDlvEdit(V1FbpDraftPickupDlvEditRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftpickup.V1FbpDraftPickupDlvEditResponse.class).execute("/v1/fbp/draft/pick-up/dlv/edit", request);
    }

    @Override
    public V1FbpDraftPickUpProductValidateResponse fbpDraftPickUpProductValidate(V1FbpDraftPickUpProductValidateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftpickup.V1FbpDraftPickUpProductValidateResponse.class).execute("/v1/fbp/draft/pick-up/product/validate", request);
    }

    @Override
    public V1FbpDraftPickUpRegistrateResponse fbpDraftPickUpRegistrate(V1FbpDraftPickUpRegistrateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftpickup.V1FbpDraftPickUpRegistrateResponse.class).execute("/v1/fbp/draft/pick-up/registrate", request);
    }

}
