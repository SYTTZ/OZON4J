package io.github.syttz.ozon4j.core.api.reviewapibeta;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateRequest;
import io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateResponse;
import io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductAddRequest;
import io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductAddResponse;
import io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductDeleteRequest;
import io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductDeleteResponse;
import io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductListDetailedRequest;
import io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductListDetailedResponse;
import io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductListRequest;
import io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductListResponse;
import io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductRepeatRequest;
import io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductRepeatResponse;
import io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductToggleRequest;
import io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductToggleResponse;
import io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductUpdateTargetRequest;
import io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductUpdateTargetResponse;
import java.io.IOException;

/**
 * ReviewAPIBeta 相关接口（由 paths 生成）
 *
 * 共 8 个同步方法，失败抛 OzonErrorException。
 */
public interface ReviewAPIBetaApi {

    /**
     * 启动计划的回复收集
     *
     * POST /v1/review/first-reviews-collection/planned-product/activate
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：官方已下线，无同路径替代。
     *
     * @deprecated 官方已下线，无同路径替代，该接口在服务端已返回 404，请改用替代版本。
     */
    Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateResponse reviewFirstReviewsCollectionPlannedProductActivate(Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateRequest request) throws OzonErrorException, IOException;

    /**
     * 添加商品到回复集中
     *
     * POST /v1/review/first-reviews-collection/product/add
     */
    Reviewv1ReviewFirstReviewsCollectionProductAddResponse reviewFirstReviewsCollectionProductAdd(Reviewv1ReviewFirstReviewsCollectionProductAddRequest request) throws OzonErrorException, IOException;

    /**
     * 从回顾集中删除
     *
     * POST /v1/review/first-reviews-collection/product/delete
     */
    Reviewv1ReviewFirstReviewsCollectionProductDeleteResponse reviewFirstReviewsCollectionProductDelete(Reviewv1ReviewFirstReviewsCollectionProductDeleteRequest request) throws OzonErrorException, IOException;

    /**
     * 获取参与回复收集的商品列表
     *
     * POST /v1/review/first-reviews-collection/product/list
     */
    Reviewv1ReviewFirstReviewsCollectionProductListResponse reviewFirstReviewsCollectionProductList(Reviewv1ReviewFirstReviewsCollectionProductListRequest request) throws OzonErrorException, IOException;

    /**
     * 在回顾收集中获取有关商品的信息
     *
     * POST /v1/review/first-reviews-collection/product/list-detailed
     */
    Reviewv1ReviewFirstReviewsCollectionProductListDetailedResponse reviewFirstReviewsCollectionProductListDetailed(Reviewv1ReviewFirstReviewsCollectionProductListDetailedRequest request) throws OzonErrorException, IOException;

    /**
     * 复制回复收集
     *
     * POST /v1/review/first-reviews-collection/product/repeat
     */
    Reviewv1ReviewFirstReviewsCollectionProductRepeatResponse reviewFirstReviewsCollectionProductRepeat(Reviewv1ReviewFirstReviewsCollectionProductRepeatRequest request) throws OzonErrorException, IOException;

    /**
     * 停止或继续收集反
     *
     * POST /v1/review/first-reviews-collection/product/toggle
     */
    Reviewv1ReviewFirstReviewsCollectionProductToggleResponse reviewFirstReviewsCollectionProductToggle(Reviewv1ReviewFirstReviewsCollectionProductToggleRequest request) throws OzonErrorException, IOException;

    /**
     * 改变评论的目标
     *
     * POST /v1/review/first-reviews-collection/product/update-target
     */
    Reviewv1ReviewFirstReviewsCollectionProductUpdateTargetResponse reviewFirstReviewsCollectionProductUpdateTarget(Reviewv1ReviewFirstReviewsCollectionProductUpdateTargetRequest request) throws OzonErrorException, IOException;

}
