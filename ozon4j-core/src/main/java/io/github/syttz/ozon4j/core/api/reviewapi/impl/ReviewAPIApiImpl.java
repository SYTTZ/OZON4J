package io.github.syttz.ozon4j.core.api.reviewapi.impl;

import io.github.syttz.ozon4j.core.api.reviewapi.ReviewAPIApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewChangeStatusV2Request;
import io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewCommentDeleteV2Request;
import io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewCountV2Response;
import io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewInfoV2Request;
import io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewInfoV2Response;
import io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewListV2Request;
import io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewListV2Response;
import io.github.syttz.ozon4j.model.reviewapi.V1CommentCreateRequest;
import io.github.syttz.ozon4j.model.reviewapi.V1CommentCreateResponse;
import io.github.syttz.ozon4j.model.reviewapi.V1CommentDeleteRequest;
import io.github.syttz.ozon4j.model.reviewapi.V1CommentListRequest;
import io.github.syttz.ozon4j.model.reviewapi.V1CommentListResponse;
import io.github.syttz.ozon4j.model.reviewapi.V1ReviewChangeStatusRequest;
import io.github.syttz.ozon4j.model.reviewapi.V1ReviewCountResponse;
import io.github.syttz.ozon4j.model.reviewapi.V1ReviewInfoRequest;
import io.github.syttz.ozon4j.model.reviewapi.V1ReviewInfoResponse;
import io.github.syttz.ozon4j.model.reviewapi.V1ReviewListRequest;
import io.github.syttz.ozon4j.model.reviewapi.V1ReviewListResponse;
import java.io.IOException;

/**
 * ReviewAPIApi 的默认实现（OkHttp 异步）
 */
public class ReviewAPIApiImpl implements ReviewAPIApi {

    private final OzonHttpClient httpClient;

    public ReviewAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1CommentCreateResponse commentCreate(V1CommentCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reviewapi.V1CommentCreateResponse.class).execute("/v1/review/comment/create", request);
    }

    @Override
    public OzonHttpClient.Empty commentDelete(V1CommentDeleteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/review/comment/delete", request);
    }

    @Override
    public OzonHttpClient.Empty reviewCommentDeleteV2(Reviewv2ReviewCommentDeleteV2Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v2/review/comment/delete", request);
    }

    @Override
    public V1CommentListResponse commentList(V1CommentListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reviewapi.V1CommentListResponse.class).execute("/v1/review/comment/list", request);
    }

    @Override
    public OzonHttpClient.Empty reviewChangeStatus(V1ReviewChangeStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/review/change-status", request);
    }

    @Override
    public OzonHttpClient.Empty reviewChangeStatusV2(Reviewv2ReviewChangeStatusV2Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v2/review/change-status", request);
    }

    @Override
    public V1ReviewCountResponse reviewCount() throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reviewapi.V1ReviewCountResponse.class).execute("/v1/review/count", null);
    }

    @Override
    public Reviewv2ReviewCountV2Response reviewCountV2() throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewCountV2Response.class).execute("/v2/review/count", null);
    }

    @Override
    public V1ReviewInfoResponse reviewInfo(V1ReviewInfoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reviewapi.V1ReviewInfoResponse.class).execute("/v1/review/info", request);
    }

    @Override
    public Reviewv2ReviewInfoV2Response reviewInfoV2(Reviewv2ReviewInfoV2Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewInfoV2Response.class).execute("/v2/review/info", request);
    }

    @Override
    public V1ReviewListResponse reviewList(V1ReviewListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reviewapi.V1ReviewListResponse.class).execute("/v1/review/list", request);
    }

    @Override
    public Reviewv2ReviewListV2Response reviewListV2(Reviewv2ReviewListV2Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reviewapi.Reviewv2ReviewListV2Response.class).execute("/v2/review/list", request);
    }

}
