package io.github.syttz.ozon4j.core.api.promos;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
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
 * Promos 相关接口（由 paths 生成）
 *
 * 共 16 个同步方法，失败抛 OzonErrorException。
 */
public interface PromosApi {

    /**
     * 股票列表
     *
     * GET /v1/actions
     */
    SellerapiGetSellerActionsV1Response promos() throws OzonErrorException, IOException;

    /**
     * 股票可用商品的列表
     *
     * POST /v1/actions/candidates
     */
    SellerapiGetSellerProductV1Response promosCandidates(SellerapiGetSellerProductV1Request request) throws OzonErrorException, IOException;

    /**
     * 获取可以参与股票的商品列表
     *
     * POST /v2/actions/candidates
     */
    Actionsv2ActionsCandidatesResponse actionsCandidates(Actionsv2ActionsCandidatesRequest request) throws OzonErrorException, IOException;

    /**
     * 股票参与者名单
     *
     * POST /v1/actions/products
     */
    SellerapiGetSellerProductV1Response promosProducts(SellerapiGetSellerProductV1Request request) throws OzonErrorException, IOException;

    /**
     * 获取参与该股的商品列表
     *
     * POST /v2/actions/products
     */
    Actionsv2ActionsProductsResponse actionsProducts(Actionsv2ActionsProductsRequest request) throws OzonErrorException, IOException;

    /**
     * 加入商品到股
     *
     * POST /v1/actions/products/activate
     */
    SellerapiProductV1Response promosProductsActivate(SellerapiActivateProductV1Request request) throws OzonErrorException, IOException;

    /**
     * 加入或更新商品
     *
     * POST /v1/actions/products/update
     */
    Actionsv1ActionsProductsUpdateResponse actionsProductsUpdate(Actionsv1ActionsProductsUpdateRequest request) throws OzonErrorException, IOException;

    /**
     * 删除商品
     *
     * POST /v1/actions/products/deactivate
     */
    SellerapiProductV1ResponseDeactivate promosProductsDeactivate(SellerapiProductIDsV1Request request) throws OzonErrorException, IOException;

    /**
     * 删除产品从"促销代码"活动中
     *
     * POST /v2/actions/products/deactivate
     */
    Actionsv2ActionsProductsDeactivateResponse actionsProductsDeactivate(Actionsv2ActionsProductsDeactivateRequest request) throws OzonErrorException, IOException;

    /**
     * 折扣申请列表
     *
     * POST /v1/actions/discounts-task/list
     */
    V1GetDiscountTaskListResponse taskList(V1GetDiscountTaskListRequest request) throws OzonErrorException, IOException;

    /**
     * 批准优惠申请
     *
     * POST /v1/actions/discounts-task/approve
     */
    V1ApproveDeclineDiscountTasksResponse taskApprove(V1ApproveDiscountTasksRequest request) throws OzonErrorException, IOException;

    /**
     * 拒绝使用折扣
     *
     * POST /v1/actions/discounts-task/decline
     */
    V1ApproveDeclineDiscountTasksResponse taskDecline(V1DeclineDiscountTasksRequest request) throws OzonErrorException, IOException;

    /**
     * 从汽车添加到股票中获取商品清单
     *
     * POST /v2/actions/auto-add/products/list
     */
    Actionsv2ActionsAutoAddProductsListResponse actionsAutoAddProductsListV2(Actionsv2ActionsAutoAddProductsListRequest request) throws OzonErrorException, IOException;

    /**
     * 获取可用商品列表,以添加汽车到股票
     *
     * POST /v2/actions/auto-add/products/candidates
     */
    Actionsv2ActionsAutoAddProductsCandidatesResponse actionsAutoAddProductsCandidatesV2(Actionsv2ActionsAutoAddProductsCandidatesRequest request) throws OzonErrorException, IOException;

    /**
     * 从汽车补充到股份中删除货物
     *
     * POST /v2/actions/auto-add/products/delete
     */
    Actionsv2ActionsAutoAddProductsDeleteResponse actionsAutoAddProductsDeleteV2(Actionsv2ActionsAutoAddProductsDeleteRequest request) throws OzonErrorException, IOException;

    /**
     * 加入或更新汽车添加到股票中的商品
     *
     * POST /v2/actions/auto-add/products/update
     */
    Actionsv2ActionsAutoAddProductsUpdateResponse actionsAutoAddProductsUpdateV2(Actionsv2ActionsAutoAddProductsUpdateRequest request) throws OzonErrorException, IOException;

}
