package io.github.syttz.ozon4j.core.api.draftdrop.impl;

import io.github.syttz.ozon4j.core.api.draftdrop.DraftDropOffFBPApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffCreateRequest;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffCreateResponse;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffDeleteRequest;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffDeleteResponse;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffDlvEditRequest;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffDlvEditResponse;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffPointListRequest;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffPointListResponse;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffPointTimetableRequest;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffPointTimetableResponse;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffProductValidateRequest;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffProductValidateResponse;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffProvinceListRequest;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffProvinceListResponse;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffRegistrateRequest;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffRegistrateResponse;
import java.io.IOException;

/**
 * DraftDropOffFBPApi 的默认实现（OkHttp 异步）
 */
public class DraftDropOffFBPApiImpl implements DraftDropOffFBPApi {

    private final OzonHttpClient httpClient;

    public DraftDropOffFBPApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1FbpDraftDropOffCreateResponse fbpDraftDropOffCreate(V1FbpDraftDropOffCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffCreateResponse.class).execute("/v1/fbp/draft/drop-off/create", request);
    }

    @Override
    public V1FbpDraftDropOffDeleteResponse fbpDraftDropOffDelete(V1FbpDraftDropOffDeleteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffDeleteResponse.class).execute("/v1/fbp/draft/drop-off/delete", request);
    }

    @Override
    public V1FbpDraftDropOffDlvEditResponse fbpDraftDropOffDlvEdit(V1FbpDraftDropOffDlvEditRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffDlvEditResponse.class).execute("/v1/fbp/draft/drop-off/dlv/edit", request);
    }

    @Override
    public V1FbpDraftDropOffRegistrateResponse fbpDraftDropOffRegistrate(V1FbpDraftDropOffRegistrateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffRegistrateResponse.class).execute("/v1/fbp/draft/drop-off/registrate", request);
    }

    @Override
    public V1FbpDraftDropOffProvinceListResponse fbpDraftDropOffProvinceList(V1FbpDraftDropOffProvinceListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffProvinceListResponse.class).execute("/v1/fbp/draft/drop-off/province/list", request);
    }

    @Override
    public V1FbpDraftDropOffPointListResponse fbpDraftDropOffPointList(V1FbpDraftDropOffPointListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffPointListResponse.class).execute("/v1/fbp/draft/drop-off/point/list", request);
    }

    @Override
    public V1FbpDraftDropOffPointTimetableResponse fbpDraftDropOffPointTimetable(V1FbpDraftDropOffPointTimetableRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffPointTimetableResponse.class).execute("/v1/fbp/draft/drop-off/point/timetable", request);
    }

    @Override
    public V1FbpDraftDropOffProductValidateResponse fbpDraftDropOffProductValidate(V1FbpDraftDropOffProductValidateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffProductValidateResponse.class).execute("/v1/fbp/draft/drop-off/product/validate", request);
    }

}
