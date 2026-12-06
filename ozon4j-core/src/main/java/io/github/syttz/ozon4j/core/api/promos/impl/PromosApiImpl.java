package io.github.syttz.ozon4j.core.api.promos.impl;

import io.github.syttz.ozon4j.core.api.promos.PromosApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.promos.Actionsv1ActionsProductsUpdateRequest;
import io.github.syttz.ozon4j.model.promos.Actionsv1ActionsProductsUpdateResponse;
import io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsCandidatesRequest;
import io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsCandidatesResponse;
import io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsDeleteRequest;
import io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsDeleteResponse;
import io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsListRequest;
import io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsListResponse;
import io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsUpdateRequest;
import io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsUpdateResponse;
import io.github.syttz.ozon4j.model.promos.Actionsv2ActionsCandidatesRequest;
import io.github.syttz.ozon4j.model.promos.Actionsv2ActionsCandidatesResponse;
import io.github.syttz.ozon4j.model.promos.Actionsv2ActionsProductsDeactivateRequest;
import io.github.syttz.ozon4j.model.promos.Actionsv2ActionsProductsDeactivateResponse;
import io.github.syttz.ozon4j.model.promos.Actionsv2ActionsProductsRequest;
import io.github.syttz.ozon4j.model.promos.Actionsv2ActionsProductsResponse;
import io.github.syttz.ozon4j.model.promos.SellerapiActivateProductV1Request;
import io.github.syttz.ozon4j.model.promos.SellerapiGetSellerActionsV1Response;
import io.github.syttz.ozon4j.model.promos.SellerapiGetSellerProductV1Request;
import io.github.syttz.ozon4j.model.promos.SellerapiGetSellerProductV1Response;
import io.github.syttz.ozon4j.model.promos.SellerapiProductIDsV1Request;
import io.github.syttz.ozon4j.model.promos.SellerapiProductV1Response;
import io.github.syttz.ozon4j.model.promos.SellerapiProductV1ResponseDeactivate;
import io.github.syttz.ozon4j.model.promos.V1ApproveDeclineDiscountTasksResponse;
import io.github.syttz.ozon4j.model.promos.V1ApproveDiscountTasksRequest;
import io.github.syttz.ozon4j.model.promos.V1DeclineDiscountTasksRequest;
import io.github.syttz.ozon4j.model.promos.V1GetDiscountTaskListRequest;
import io.github.syttz.ozon4j.model.promos.V1GetDiscountTaskListResponse;
import java.io.IOException;

/**
 * PromosApi 的默认实现（OkHttp 异步）
 */
public class PromosApiImpl implements PromosApi {

    private final OzonHttpClient httpClient;

    public PromosApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public SellerapiGetSellerActionsV1Response promos() throws OzonErrorException, IOException {
        return httpClient.get("/v1/actions", io.github.syttz.ozon4j.model.promos.SellerapiGetSellerActionsV1Response.class);
    }

    @Override
    public SellerapiGetSellerProductV1Response promosCandidates(SellerapiGetSellerProductV1Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.promos.SellerapiGetSellerProductV1Response.class).execute("/v1/actions/candidates", request);
    }

    @Override
    public Actionsv2ActionsCandidatesResponse actionsCandidates(Actionsv2ActionsCandidatesRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.promos.Actionsv2ActionsCandidatesResponse.class).execute("/v2/actions/candidates", request);
    }

    @Override
    public SellerapiGetSellerProductV1Response promosProducts(SellerapiGetSellerProductV1Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.promos.SellerapiGetSellerProductV1Response.class).execute("/v1/actions/products", request);
    }

    @Override
    public Actionsv2ActionsProductsResponse actionsProducts(Actionsv2ActionsProductsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.promos.Actionsv2ActionsProductsResponse.class).execute("/v2/actions/products", request);
    }

    @Override
    public SellerapiProductV1Response promosProductsActivate(SellerapiActivateProductV1Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.promos.SellerapiProductV1Response.class).execute("/v1/actions/products/activate", request);
    }

    @Override
    public Actionsv1ActionsProductsUpdateResponse actionsProductsUpdate(Actionsv1ActionsProductsUpdateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.promos.Actionsv1ActionsProductsUpdateResponse.class).execute("/v1/actions/products/update", request);
    }

    @Override
    public SellerapiProductV1ResponseDeactivate promosProductsDeactivate(SellerapiProductIDsV1Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.promos.SellerapiProductV1ResponseDeactivate.class).execute("/v1/actions/products/deactivate", request);
    }

    @Override
    public Actionsv2ActionsProductsDeactivateResponse actionsProductsDeactivate(Actionsv2ActionsProductsDeactivateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.promos.Actionsv2ActionsProductsDeactivateResponse.class).execute("/v2/actions/products/deactivate", request);
    }

    @Override
    public V1GetDiscountTaskListResponse taskList(V1GetDiscountTaskListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.promos.V1GetDiscountTaskListResponse.class).execute("/v1/actions/discounts-task/list", request);
    }

    @Override
    public V1ApproveDeclineDiscountTasksResponse taskApprove(V1ApproveDiscountTasksRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.promos.V1ApproveDeclineDiscountTasksResponse.class).execute("/v1/actions/discounts-task/approve", request);
    }

    @Override
    public V1ApproveDeclineDiscountTasksResponse taskDecline(V1DeclineDiscountTasksRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.promos.V1ApproveDeclineDiscountTasksResponse.class).execute("/v1/actions/discounts-task/decline", request);
    }

    @Override
    public Actionsv2ActionsAutoAddProductsListResponse actionsAutoAddProductsListV2(Actionsv2ActionsAutoAddProductsListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsListResponse.class).execute("/v2/actions/auto-add/products/list", request);
    }

    @Override
    public Actionsv2ActionsAutoAddProductsCandidatesResponse actionsAutoAddProductsCandidatesV2(Actionsv2ActionsAutoAddProductsCandidatesRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsCandidatesResponse.class).execute("/v2/actions/auto-add/products/candidates", request);
    }

    @Override
    public Actionsv2ActionsAutoAddProductsDeleteResponse actionsAutoAddProductsDeleteV2(Actionsv2ActionsAutoAddProductsDeleteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsDeleteResponse.class).execute("/v2/actions/auto-add/products/delete", request);
    }

    @Override
    public Actionsv2ActionsAutoAddProductsUpdateResponse actionsAutoAddProductsUpdateV2(Actionsv2ActionsAutoAddProductsUpdateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.promos.Actionsv2ActionsAutoAddProductsUpdateResponse.class).execute("/v2/actions/auto-add/products/update", request);
    }

}
