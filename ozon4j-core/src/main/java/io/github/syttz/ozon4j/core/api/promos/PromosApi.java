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
     * Список акций
     *
     * GET /v1/actions
     */
    SellerapiGetSellerActionsV1Response promos() throws OzonErrorException, IOException;

    /**
     * Список доступных для акции товаров
     *
     * POST /v1/actions/candidates
     */
    SellerapiGetSellerProductV1Response promosCandidates(SellerapiGetSellerProductV1Request request) throws OzonErrorException, IOException;

    /**
     * Получить список товаров, которые могут участвовать в акции
     *
     * POST /v2/actions/candidates
     */
    Actionsv2ActionsCandidatesResponse actionsCandidates(Actionsv2ActionsCandidatesRequest request) throws OzonErrorException, IOException;

    /**
     * Список участвующих в акции товаров
     *
     * POST /v1/actions/products
     */
    SellerapiGetSellerProductV1Response promosProducts(SellerapiGetSellerProductV1Request request) throws OzonErrorException, IOException;

    /**
     * Получить список товаров, которые участвуют в акции
     *
     * POST /v2/actions/products
     */
    Actionsv2ActionsProductsResponse actionsProducts(Actionsv2ActionsProductsRequest request) throws OzonErrorException, IOException;

    /**
     * Добавить товар в акцию
     *
     * POST /v1/actions/products/activate
     */
    SellerapiProductV1Response promosProductsActivate(SellerapiActivateProductV1Request request) throws OzonErrorException, IOException;

    /**
     * Добавить или обновить товар в акции
     *
     * POST /v1/actions/products/update
     */
    Actionsv1ActionsProductsUpdateResponse actionsProductsUpdate(Actionsv1ActionsProductsUpdateRequest request) throws OzonErrorException, IOException;

    /**
     * Удалить товары из акции
     *
     * POST /v1/actions/products/deactivate
     */
    SellerapiProductV1ResponseDeactivate promosProductsDeactivate(SellerapiProductIDsV1Request request) throws OzonErrorException, IOException;

    /**
     * Удалить товары из акции «Промокоды»
     *
     * POST /v2/actions/products/deactivate
     */
    Actionsv2ActionsProductsDeactivateResponse actionsProductsDeactivate(Actionsv2ActionsProductsDeactivateRequest request) throws OzonErrorException, IOException;

    /**
     * Список заявок на скидку
     *
     * POST /v1/actions/discounts-task/list
     */
    V1GetDiscountTaskListResponse taskList(V1GetDiscountTaskListRequest request) throws OzonErrorException, IOException;

    /**
     * Согласовать заявку на скидку
     *
     * POST /v1/actions/discounts-task/approve
     */
    V1ApproveDeclineDiscountTasksResponse taskApprove(V1ApproveDiscountTasksRequest request) throws OzonErrorException, IOException;

    /**
     * Отклонить заявку на скидку
     *
     * POST /v1/actions/discounts-task/decline
     */
    V1ApproveDeclineDiscountTasksResponse taskDecline(V1DeclineDiscountTasksRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список товаров из автодобавления в акцию
     *
     * POST /v2/actions/auto-add/products/list
     */
    Actionsv2ActionsAutoAddProductsListResponse actionsAutoAddProductsListV2(Actionsv2ActionsAutoAddProductsListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список доступных товаров для автодобавления в акцию
     *
     * POST /v2/actions/auto-add/products/candidates
     */
    Actionsv2ActionsAutoAddProductsCandidatesResponse actionsAutoAddProductsCandidatesV2(Actionsv2ActionsAutoAddProductsCandidatesRequest request) throws OzonErrorException, IOException;

    /**
     * Удалить товары из автодобавления в акцию
     *
     * POST /v2/actions/auto-add/products/delete
     */
    Actionsv2ActionsAutoAddProductsDeleteResponse actionsAutoAddProductsDeleteV2(Actionsv2ActionsAutoAddProductsDeleteRequest request) throws OzonErrorException, IOException;

    /**
     * Добавить или обновить товары в автодобавлении в акцию
     *
     * POST /v2/actions/auto-add/products/update
     */
    Actionsv2ActionsAutoAddProductsUpdateResponse actionsAutoAddProductsUpdateV2(Actionsv2ActionsAutoAddProductsUpdateRequest request) throws OzonErrorException, IOException;

}
