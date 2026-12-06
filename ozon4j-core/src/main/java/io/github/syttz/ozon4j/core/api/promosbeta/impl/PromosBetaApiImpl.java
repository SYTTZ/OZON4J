package io.github.syttz.ozon4j.core.api.promosbeta.impl;

import io.github.syttz.ozon4j.core.api.promosbeta.PromosBetaApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsCandidatesRequest;
import io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsCandidatesResponse;
import io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsDeleteRequest;
import io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsDeleteResponse;
import io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsListRequest;
import io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsListResponse;
import io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsUpdateRequest;
import io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsUpdateResponse;
import java.io.IOException;

/**
 * PromosBetaApi 的默认实现（OkHttp 异步）
 */
public class PromosBetaApiImpl implements PromosBetaApi {

    private final OzonHttpClient httpClient;

    public PromosBetaApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public Actionsv1ActionsAutoAddProductsListResponse actionsAutoAddProductsList(Actionsv1ActionsAutoAddProductsListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsListResponse.class).execute("/v1/actions/auto-add/products/list", request);
    }

    @Override
    public Actionsv1ActionsAutoAddProductsCandidatesResponse actionsAutoAddProductsCandidates(Actionsv1ActionsAutoAddProductsCandidatesRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsCandidatesResponse.class).execute("/v1/actions/auto-add/products/candidates", request);
    }

    @Override
    public Actionsv1ActionsAutoAddProductsDeleteResponse actionsAutoAddProductsDelete(Actionsv1ActionsAutoAddProductsDeleteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsDeleteResponse.class).execute("/v1/actions/auto-add/products/delete", request);
    }

    @Override
    public Actionsv1ActionsAutoAddProductsUpdateResponse actionsAutoAddProductsUpdate(Actionsv1ActionsAutoAddProductsUpdateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.promosbeta.Actionsv1ActionsAutoAddProductsUpdateResponse.class).execute("/v1/actions/auto-add/products/update", request);
    }

}
