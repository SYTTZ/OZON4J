package com.syt.ozon4j.core.api.draftdrop.impl;

import com.syt.ozon4j.core.api.draftdrop.DraftDropOffFBPApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffCreateRequest;
import com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffCreateResponse;
import com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffDeleteRequest;
import com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffDeleteResponse;
import com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffDlvEditRequest;
import com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffDlvEditResponse;
import com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffPointListRequest;
import com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffPointListResponse;
import com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffPointTimetableRequest;
import com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffPointTimetableResponse;
import com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffProductValidateRequest;
import com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffProductValidateResponse;
import com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffProvinceListRequest;
import com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffProvinceListResponse;
import com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffRegistrateRequest;
import com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffRegistrateResponse;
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
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1FbpDraftDropOffCreateResponse fbpDraftDropOffCreate(V1FbpDraftDropOffCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffCreateResponse.class).execute("/v1/fbp/draft/drop-off/create", request);
    }

    @Override
    public V1FbpDraftDropOffDeleteResponse fbpDraftDropOffDelete(V1FbpDraftDropOffDeleteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffDeleteResponse.class).execute("/v1/fbp/draft/drop-off/delete", request);
    }

    @Override
    public V1FbpDraftDropOffDlvEditResponse fbpDraftDropOffDlvEdit(V1FbpDraftDropOffDlvEditRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffDlvEditResponse.class).execute("/v1/fbp/draft/drop-off/dlv/edit", request);
    }

    @Override
    public V1FbpDraftDropOffRegistrateResponse fbpDraftDropOffRegistrate(V1FbpDraftDropOffRegistrateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffRegistrateResponse.class).execute("/v1/fbp/draft/drop-off/registrate", request);
    }

    @Override
    public V1FbpDraftDropOffProvinceListResponse fbpDraftDropOffProvinceList(V1FbpDraftDropOffProvinceListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffProvinceListResponse.class).execute("/v1/fbp/draft/drop-off/province/list", request);
    }

    @Override
    public V1FbpDraftDropOffPointListResponse fbpDraftDropOffPointList(V1FbpDraftDropOffPointListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffPointListResponse.class).execute("/v1/fbp/draft/drop-off/point/list", request);
    }

    @Override
    public V1FbpDraftDropOffPointTimetableResponse fbpDraftDropOffPointTimetable(V1FbpDraftDropOffPointTimetableRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffPointTimetableResponse.class).execute("/v1/fbp/draft/drop-off/point/timetable", request);
    }

    @Override
    public V1FbpDraftDropOffProductValidateResponse fbpDraftDropOffProductValidate(V1FbpDraftDropOffProductValidateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.draftdrop.V1FbpDraftDropOffProductValidateResponse.class).execute("/v1/fbp/draft/drop-off/product/validate", request);
    }

}
