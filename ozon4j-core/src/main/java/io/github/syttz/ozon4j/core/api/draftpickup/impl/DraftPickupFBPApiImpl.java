package io.github.syttz.ozon4j.core.api.draftpickup.impl;

import io.github.syttz.ozon4j.core.api.draftpickup.DraftPickupFBPApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpDeleteRequest;
import io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpDeleteResponse;
import io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpProductValidateRequest;
import io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpProductValidateResponse;
import io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpRegistrateRequest;
import io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpRegistrateResponse;
import io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickupCreateRequest;
import io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickupCreateResponse;
import io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickupDlvEditRequest;
import io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickupDlvEditResponse;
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
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1FbpDraftPickupCreateResponse fbpDraftPickupCreate(V1FbpDraftPickupCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickupCreateResponse.class).execute("/v1/fbp/draft/pick-up/create", request);
    }

    @Override
    public V1FbpDraftPickUpDeleteResponse fbpDraftPickUpDelete(V1FbpDraftPickUpDeleteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpDeleteResponse.class).execute("/v1/fbp/draft/pick-up/delete", request);
    }

    @Override
    public V1FbpDraftPickupDlvEditResponse fbpDraftPickupDlvEdit(V1FbpDraftPickupDlvEditRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickupDlvEditResponse.class).execute("/v1/fbp/draft/pick-up/dlv/edit", request);
    }

    @Override
    public V1FbpDraftPickUpProductValidateResponse fbpDraftPickUpProductValidate(V1FbpDraftPickUpProductValidateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpProductValidateResponse.class).execute("/v1/fbp/draft/pick-up/product/validate", request);
    }

    @Override
    public V1FbpDraftPickUpRegistrateResponse fbpDraftPickUpRegistrate(V1FbpDraftPickUpRegistrateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpRegistrateResponse.class).execute("/v1/fbp/draft/pick-up/registrate", request);
    }

}
