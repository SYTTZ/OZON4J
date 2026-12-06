package io.github.syttz.ozon4j.core.api.draftpickup;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpDeleteRequest;
import io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpDeleteResponse;
import io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpProductValidateRequest;
import io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpProductValidateResponse;
import io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpRegistrateRequest;
import io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickUpRegistrateResponse;
import io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickupCreateRequest;
import io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickupCreateResponse;
import io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickupDlvEditRequest;
import io.github.syttz.ozon4j.model.draftpickup.V1FbpDraftPickupDlvEditResponse;
import java.io.IOException;

/**
 * DraftPickupFBP 相关接口（由 paths 生成）
 *
 * 共 5 个同步方法，失败抛 OzonErrorException。
 */
public interface DraftPickupFBPApi {

    /**
     * Создать черновик заявки на pick-up поставку
     *
     * POST /v1/fbp/draft/pick-up/create
     */
    V1FbpDraftPickupCreateResponse fbpDraftPickupCreate(V1FbpDraftPickupCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Отменить черновик заявки на pick-up поставку
     *
     * POST /v1/fbp/draft/pick-up/delete
     */
    V1FbpDraftPickUpDeleteResponse fbpDraftPickUpDelete(V1FbpDraftPickUpDeleteRequest request) throws OzonErrorException, IOException;

    /**
     * Изменить черновик заявки на pick-up поставку
     *
     * POST /v1/fbp/draft/pick-up/dlv/edit
     */
    V1FbpDraftPickupDlvEditResponse fbpDraftPickupDlvEdit(V1FbpDraftPickupDlvEditRequest request) throws OzonErrorException, IOException;

    /**
     * Провалидировать список товаров для pick-up поставки
     *
     * POST /v1/fbp/draft/pick-up/product/validate
     */
    V1FbpDraftPickUpProductValidateResponse fbpDraftPickUpProductValidate(V1FbpDraftPickUpProductValidateRequest request) throws OzonErrorException, IOException;

    /**
     * Перевести черновик в действующую поставку
     *
     * POST /v1/fbp/draft/pick-up/registrate
     */
    V1FbpDraftPickUpRegistrateResponse fbpDraftPickUpRegistrate(V1FbpDraftPickUpRegistrateRequest request) throws OzonErrorException, IOException;

}
