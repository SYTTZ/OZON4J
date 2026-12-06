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
