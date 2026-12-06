package io.github.syttz.ozon4j.core.api.reviewapi;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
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
 * ReviewAPI 相关接口（由 paths 生成）
 *
 * 共 12 个同步方法，失败抛 OzonErrorException。
 */
public interface ReviewAPIApi {

    /**
     * Оставить комментарий на отзыв
     *
     * POST /v1/review/comment/create
     */
    V1CommentCreateResponse commentCreate(V1CommentCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Удалить комментарий на отзыв
     *
     * POST /v1/review/comment/delete
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty commentDelete(V1CommentDeleteRequest request) throws OzonErrorException, IOException;

    /**
     * Удалить комментарий на отзыв
     *
     * POST /v2/review/comment/delete
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty reviewCommentDeleteV2(Reviewv2ReviewCommentDeleteV2Request request) throws OzonErrorException, IOException;

    /**
     * Получить список комментариев на отзыв
     *
     * POST /v1/review/comment/list
     */
    V1CommentListResponse commentList(V1CommentListRequest request) throws OzonErrorException, IOException;

    /**
     * Изменить статус отзывов
     *
     * POST /v1/review/change-status
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty reviewChangeStatus(V1ReviewChangeStatusRequest request) throws OzonErrorException, IOException;

    /**
     * Изменить статус отзывов
     *
     * POST /v2/review/change-status
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty reviewChangeStatusV2(Reviewv2ReviewChangeStatusV2Request request) throws OzonErrorException, IOException;

    /**
     * Количество отзывов по статусам
     *
     * POST /v1/review/count
     */
    V1ReviewCountResponse reviewCount() throws OzonErrorException, IOException;

    /**
     * Получить количество отзывов по статусам
     *
     * POST /v2/review/count
     */
    Reviewv2ReviewCountV2Response reviewCountV2() throws OzonErrorException, IOException;

    /**
     * Получить информацию об отзыве
     *
     * POST /v1/review/info
     */
    V1ReviewInfoResponse reviewInfo(V1ReviewInfoRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию по отзыву
     *
     * POST /v2/review/info
     */
    Reviewv2ReviewInfoV2Response reviewInfoV2(Reviewv2ReviewInfoV2Request request) throws OzonErrorException, IOException;

    /**
     * Получить список отзывов
     *
     * POST /v1/review/list
     */
    V1ReviewListResponse reviewList(V1ReviewListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список отзывов
     *
     * POST /v2/review/list
     */
    Reviewv2ReviewListV2Response reviewListV2(Reviewv2ReviewListV2Request request) throws OzonErrorException, IOException;

}
