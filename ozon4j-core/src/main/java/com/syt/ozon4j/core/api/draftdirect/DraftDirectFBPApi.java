package com.syt.ozon4j.core.api.draftdirect;

import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.http.OzonHttpClients;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectCreateRequest;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectCreateResponse;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectDeleteRequest;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectDeleteResponse;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectGetTimeslotRequest;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectGetTimeslotResponse;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectProductValidateRequest;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectProductValidateResponse;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectRegistrateRequest;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectRegistrateResponse;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectSellerDlvCreateRequest;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectSellerDlvCreateResponse;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectSellerDlvEditRequest;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectSellerDlvEditResponse;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectTimeslotEditRequest;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectTimeslotEditResponse;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectTplDlvCreateRequest;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectTplDlvCreateResponse;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectTplDlvEditRequest;
import com.syt.ozon4j.model.draftdirect.V1FbpDraftDirectTplDlvEditResponse;
import java.io.IOException;

/**
 * DraftDirectFBP 相关接口（由 paths 生成）
 *
 * 共 10 个同步方法，失败抛 OzonErrorException。
 */
public interface DraftDirectFBPApi {

    /**
     * Создать черновик с доставкой силами продавца
     *
     * POST /v1/fbp/draft/direct/seller-dlv/create
     */
    V1FbpDraftDirectSellerDlvCreateResponse fbpDraftDirectSellerDlvCreate(V1FbpDraftDirectSellerDlvCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Обновить информацию о доставке силами продавца в черновике
     *
     * POST /v1/fbp/draft/direct/seller-dlv/edit
     */
    V1FbpDraftDirectSellerDlvEditResponse fbpDraftDirectSellerDlvEdit(V1FbpDraftDirectSellerDlvEditRequest request) throws OzonErrorException, IOException;

    /**
     * Отредактировать таймслот в черновике
     *
     * POST /v1/fbp/draft/direct/timeslot/edit
     */
    V1FbpDraftDirectTimeslotEditResponse fbpDraftDirectTimeslotEdit(V1FbpDraftDirectTimeslotEditRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список таймслотов для прямой поставки
     *
     * POST /v1/fbp/draft/direct/timeslot/get
     */
    V1FbpDraftDirectGetTimeslotResponse fbpDraftDirectGetTimeslot(V1FbpDraftDirectGetTimeslotRequest request) throws OzonErrorException, IOException;

    /**
     * Создать черновик заявки на поставку без указания способа доставки
     *
     * POST /v1/fbp/draft/direct/create
     */
    V1FbpDraftDirectCreateResponse fbpDraftDirectCreate(V1FbpDraftDirectCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Удалить черновик заявки на поставку
     *
     * POST /v1/fbp/draft/direct/delete
     */
    V1FbpDraftDirectDeleteResponse fbpDraftDirectDelete(V1FbpDraftDirectDeleteRequest request) throws OzonErrorException, IOException;

    /**
     * Проверить список товаров для склада партнёра
     *
     * POST /v1/fbp/draft/direct/product/validate
     */
    V1FbpDraftDirectProductValidateResponse fbpDraftDirectProductValidate(V1FbpDraftDirectProductValidateRequest request) throws OzonErrorException, IOException;

    /**
     * Перевести черновик в действующую поставку
     *
     * POST /v1/fbp/draft/direct/registrate
     */
    V1FbpDraftDirectRegistrateResponse fbpDraftDirectRegistrate(V1FbpDraftDirectRegistrateRequest request) throws OzonErrorException, IOException;

    /**
     * Создать черновик заявки на доставку сторонней транспортной компанией
     *
     * POST /v1/fbp/draft/direct/tpl-dlv/create
     */
    V1FbpDraftDirectTplDlvCreateResponse fbpDraftDirectTplDlvCreate(V1FbpDraftDirectTplDlvCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Редактировать черновик поставки со способом доставки сторонней транспортной компанией
     *
     * POST /v1/fbp/draft/direct/tpl-dlv/edit
     */
    V1FbpDraftDirectTplDlvEditResponse fbpDraftDirectTplDlvEdit(V1FbpDraftDirectTplDlvEditRequest request) throws OzonErrorException, IOException;

}
