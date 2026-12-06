package com.syt.ozon4j.core.api.reviewapibeta;

import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.http.OzonHttpClients;
import com.syt.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateRequest;
import com.syt.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateResponse;
import com.syt.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductAddRequest;
import com.syt.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductAddResponse;
import com.syt.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductDeleteRequest;
import com.syt.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductDeleteResponse;
import com.syt.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductListDetailedRequest;
import com.syt.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductListDetailedResponse;
import com.syt.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductListRequest;
import com.syt.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductListResponse;
import com.syt.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductRepeatRequest;
import com.syt.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductRepeatResponse;
import com.syt.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductToggleRequest;
import com.syt.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductToggleResponse;
import com.syt.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductUpdateTargetRequest;
import com.syt.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductUpdateTargetResponse;
import java.io.IOException;

/**
 * ReviewAPIBeta 相关接口（由 paths 生成）
 *
 * 共 8 个同步方法，失败抛 OzonErrorException。
 */
public interface ReviewAPIBetaApi {

    /**
     * Запустить запланированный сбор отзывов
     *
     * POST /v1/review/first-reviews-collection/planned-product/activate
     */
    Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateResponse reviewFirstReviewsCollectionPlannedProductActivate(Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateRequest request) throws OzonErrorException, IOException;

    /**
     * Добавить товары в сбор отзывов
     *
     * POST /v1/review/first-reviews-collection/product/add
     */
    Reviewv1ReviewFirstReviewsCollectionProductAddResponse reviewFirstReviewsCollectionProductAdd(Reviewv1ReviewFirstReviewsCollectionProductAddRequest request) throws OzonErrorException, IOException;

    /**
     * Удалить товары из сбора отзывов
     *
     * POST /v1/review/first-reviews-collection/product/delete
     */
    Reviewv1ReviewFirstReviewsCollectionProductDeleteResponse reviewFirstReviewsCollectionProductDelete(Reviewv1ReviewFirstReviewsCollectionProductDeleteRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список товаров, которые участвуют в сборе отзывов
     *
     * POST /v1/review/first-reviews-collection/product/list
     */
    Reviewv1ReviewFirstReviewsCollectionProductListResponse reviewFirstReviewsCollectionProductList(Reviewv1ReviewFirstReviewsCollectionProductListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о товарах в сборе отзывов
     *
     * POST /v1/review/first-reviews-collection/product/list-detailed
     */
    Reviewv1ReviewFirstReviewsCollectionProductListDetailedResponse reviewFirstReviewsCollectionProductListDetailed(Reviewv1ReviewFirstReviewsCollectionProductListDetailedRequest request) throws OzonErrorException, IOException;

    /**
     * Повторить сбор отзывов
     *
     * POST /v1/review/first-reviews-collection/product/repeat
     */
    Reviewv1ReviewFirstReviewsCollectionProductRepeatResponse reviewFirstReviewsCollectionProductRepeat(Reviewv1ReviewFirstReviewsCollectionProductRepeatRequest request) throws OzonErrorException, IOException;

    /**
     * Остановить или продолжить сбор отзывов
     *
     * POST /v1/review/first-reviews-collection/product/toggle
     */
    Reviewv1ReviewFirstReviewsCollectionProductToggleResponse reviewFirstReviewsCollectionProductToggle(Reviewv1ReviewFirstReviewsCollectionProductToggleRequest request) throws OzonErrorException, IOException;

    /**
     * Изменить цель по отзывам
     *
     * POST /v1/review/first-reviews-collection/product/update-target
     */
    Reviewv1ReviewFirstReviewsCollectionProductUpdateTargetResponse reviewFirstReviewsCollectionProductUpdateTarget(Reviewv1ReviewFirstReviewsCollectionProductUpdateTargetRequest request) throws OzonErrorException, IOException;

}
