package com.syt.ozon4j.core.api.sellerrating;

import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.http.OzonHttpClients;
import com.syt.ozon4j.model.pricingstrategy.V1Empty;
import com.syt.ozon4j.model.sellerrating.V1GetFBSRatingIndexInfoV1Response;
import com.syt.ozon4j.model.sellerrating.V1ListFBSRatingIndexPostingsV1Request;
import com.syt.ozon4j.model.sellerrating.V1ListFBSRatingIndexPostingsV1Response;
import com.syt.ozon4j.model.sellerrating.V1RatingHistoryV1Request;
import com.syt.ozon4j.model.sellerrating.V1RatingHistoryV1Response;
import com.syt.ozon4j.model.sellerrating.V1RatingSummaryV1Response;
import java.io.IOException;

/**
 * SellerRating 相关接口（由 paths 生成）
 *
 * 共 4 个同步方法，失败抛 OzonErrorException。
 */
public interface SellerRatingApi {

    /**
     * Получить информацию о текущих рейтингах продавца
     *
     * POST /v1/rating/summary
     */
    V1RatingSummaryV1Response ratingSummaryV1(V1Empty request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о рейтингах продавца за период
     *
     * POST /v1/rating/history
     */
    V1RatingHistoryV1Response ratingHistoryV1(V1RatingHistoryV1Request request) throws OzonErrorException, IOException;

    /**
     * Получить индекс ошибок FBS и rFBS
     *
     * POST /v1/rating/index/fbs/info
     */
    V1GetFBSRatingIndexInfoV1Response getFBSRatingIndexInfoV1() throws OzonErrorException, IOException;

    /**
     * Список отправлений, которые повлияли на индекс ошибок FBS и rFBS
     *
     * POST /v1/rating/index/fbs/posting/list
     */
    V1ListFBSRatingIndexPostingsV1Response listFBSRatingIndexPostingsV1(V1ListFBSRatingIndexPostingsV1Request request) throws OzonErrorException, IOException;

}
