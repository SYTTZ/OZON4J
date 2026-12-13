package io.github.syttz.ozon4j.core.api.promosbeta;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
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
 * PromosBeta 相关接口（由 paths 生成）
 *
 * 共 4 个同步方法，失败抛 OzonErrorException。
 */
public interface PromosBetaApi {

    /**
     * 从汽车添加到股票中获取商品清单
     *
     * POST /v1/actions/auto-add/products/list
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：已被 /v2/actions/auto-add/products/list 取代。
     *
     * @deprecated 已被 /v2/actions/auto-add/products/list 取代，该接口在服务端已返回 404，请改用替代版本。
     */
    Actionsv1ActionsAutoAddProductsListResponse actionsAutoAddProductsList(Actionsv1ActionsAutoAddProductsListRequest request) throws OzonErrorException, IOException;

    /**
     * 获取可用商品列表,以添加汽车到股票
     *
     * POST /v1/actions/auto-add/products/candidates
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：已被 /v2/actions/auto-add/products/candidates 取代。
     *
     * @deprecated 已被 /v2/actions/auto-add/products/candidates 取代，该接口在服务端已返回 404，请改用替代版本。
     */
    Actionsv1ActionsAutoAddProductsCandidatesResponse actionsAutoAddProductsCandidates(Actionsv1ActionsAutoAddProductsCandidatesRequest request) throws OzonErrorException, IOException;

    /**
     * 从汽车补充到股份中删除货物
     *
     * POST /v1/actions/auto-add/products/delete
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：已被 /v2/actions/auto-add/products/delete 取代。
     *
     * @deprecated 已被 /v2/actions/auto-add/products/delete 取代，该接口在服务端已返回 404，请改用替代版本。
     */
    Actionsv1ActionsAutoAddProductsDeleteResponse actionsAutoAddProductsDelete(Actionsv1ActionsAutoAddProductsDeleteRequest request) throws OzonErrorException, IOException;

    /**
     * 加入或更新汽车添加到股票中的商品
     *
     * POST /v1/actions/auto-add/products/update
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：已被 /v2/actions/auto-add/products/update 取代。
     *
     * @deprecated 已被 /v2/actions/auto-add/products/update 取代，该接口在服务端已返回 404，请改用替代版本。
     */
    Actionsv1ActionsAutoAddProductsUpdateResponse actionsAutoAddProductsUpdate(Actionsv1ActionsAutoAddProductsUpdateRequest request) throws OzonErrorException, IOException;

}
