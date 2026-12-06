package io.github.syttz.ozon4j.core.api.reviewapibeta.impl;

import io.github.syttz.ozon4j.core.api.reviewapibeta.ReviewAPIBetaApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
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
 * ReviewAPIBetaApi 的默认实现（OkHttp 异步）
 */
public class ReviewAPIBetaApiImpl implements ReviewAPIBetaApi {

    private final OzonHttpClient httpClient;

    public ReviewAPIBetaApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateResponse reviewFirstReviewsCollectionPlannedProductActivate(Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateResponse.class).execute("/v1/review/first-reviews-collection/planned-product/activate", request);
    }

    @Override
    public Reviewv1ReviewFirstReviewsCollectionProductAddResponse reviewFirstReviewsCollectionProductAdd(Reviewv1ReviewFirstReviewsCollectionProductAddRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductAddResponse.class).execute("/v1/review/first-reviews-collection/product/add", request);
    }

    @Override
    public Reviewv1ReviewFirstReviewsCollectionProductDeleteResponse reviewFirstReviewsCollectionProductDelete(Reviewv1ReviewFirstReviewsCollectionProductDeleteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductDeleteResponse.class).execute("/v1/review/first-reviews-collection/product/delete", request);
    }

    @Override
    public Reviewv1ReviewFirstReviewsCollectionProductListResponse reviewFirstReviewsCollectionProductList(Reviewv1ReviewFirstReviewsCollectionProductListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductListResponse.class).execute("/v1/review/first-reviews-collection/product/list", request);
    }

    @Override
    public Reviewv1ReviewFirstReviewsCollectionProductListDetailedResponse reviewFirstReviewsCollectionProductListDetailed(Reviewv1ReviewFirstReviewsCollectionProductListDetailedRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductListDetailedResponse.class).execute("/v1/review/first-reviews-collection/product/list-detailed", request);
    }

    @Override
    public Reviewv1ReviewFirstReviewsCollectionProductRepeatResponse reviewFirstReviewsCollectionProductRepeat(Reviewv1ReviewFirstReviewsCollectionProductRepeatRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductRepeatResponse.class).execute("/v1/review/first-reviews-collection/product/repeat", request);
    }

    @Override
    public Reviewv1ReviewFirstReviewsCollectionProductToggleResponse reviewFirstReviewsCollectionProductToggle(Reviewv1ReviewFirstReviewsCollectionProductToggleRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductToggleResponse.class).execute("/v1/review/first-reviews-collection/product/toggle", request);
    }

    @Override
    public Reviewv1ReviewFirstReviewsCollectionProductUpdateTargetResponse reviewFirstReviewsCollectionProductUpdateTarget(Reviewv1ReviewFirstReviewsCollectionProductUpdateTargetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reviewapibeta.Reviewv1ReviewFirstReviewsCollectionProductUpdateTargetResponse.class).execute("/v1/review/first-reviews-collection/product/update-target", request);
    }

}
