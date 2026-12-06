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
     * Получить список товаров из автодобавления в акцию
     *
     * POST /v1/actions/auto-add/products/list
     */
    Actionsv1ActionsAutoAddProductsListResponse actionsAutoAddProductsList(Actionsv1ActionsAutoAddProductsListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список доступных товаров для автодобавления в акцию
     *
     * POST /v1/actions/auto-add/products/candidates
     */
    Actionsv1ActionsAutoAddProductsCandidatesResponse actionsAutoAddProductsCandidates(Actionsv1ActionsAutoAddProductsCandidatesRequest request) throws OzonErrorException, IOException;

    /**
     * Удалить товары из автодобавления в акцию
     *
     * POST /v1/actions/auto-add/products/delete
     */
    Actionsv1ActionsAutoAddProductsDeleteResponse actionsAutoAddProductsDelete(Actionsv1ActionsAutoAddProductsDeleteRequest request) throws OzonErrorException, IOException;

    /**
     * Добавить или обновить товары в автодобавлении в акцию
     *
     * POST /v1/actions/auto-add/products/update
     */
    Actionsv1ActionsAutoAddProductsUpdateResponse actionsAutoAddProductsUpdate(Actionsv1ActionsAutoAddProductsUpdateRequest request) throws OzonErrorException, IOException;

}
