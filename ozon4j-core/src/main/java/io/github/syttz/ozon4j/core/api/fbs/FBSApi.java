package io.github.syttz.ozon4j.core.api.fbs;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.fbs.PostingBooleanResponse;
import io.github.syttz.ozon4j.model.fbs.PostingCancelFbsPostingRequest;
import io.github.syttz.ozon4j.model.fbs.PostingCancelReasonListResponse;
import io.github.syttz.ozon4j.model.fbs.PostingCancelReasonRequest;
import io.github.syttz.ozon4j.model.fbs.PostingCancelReasonResponse;
import io.github.syttz.ozon4j.model.fbs.PostingGetFbsPostingByBarcodeRequest;
import io.github.syttz.ozon4j.model.fbs.PostingMovePostingRequest;
import io.github.syttz.ozon4j.model.fbs.PostingPostingFBSPackageLabelRequest;
import io.github.syttz.ozon4j.model.fbs.PostingPostingProductCancelRequest;
import io.github.syttz.ozon4j.model.fbs.PostingPostingProductCancelResponse;
import io.github.syttz.ozon4j.model.fbs.Postingv2PostingFbsPackageLabelGetRequest;
import io.github.syttz.ozon4j.model.fbs.Postingv2PostingFbsPackageLabelGetResponse;
import io.github.syttz.ozon4j.model.fbs.Postingv3GetFbsPostingListRequest;
import io.github.syttz.ozon4j.model.fbs.Postingv3GetFbsPostingRequest;
import io.github.syttz.ozon4j.model.fbs.Postingv3GetFbsPostingUnfulfilledListRequest;
import io.github.syttz.ozon4j.model.fbs.Postingv3GetFbsPostingUnfulfilledListResponse;
import io.github.syttz.ozon4j.model.fbs.Postingv3PostingFbsPackageLabelCreateRequest;
import io.github.syttz.ozon4j.model.fbs.Postingv3PostingFbsPackageLabelCreateResponse;
import io.github.syttz.ozon4j.model.fbs.Postingv3PostingMultiBoxQtySetV3Request;
import io.github.syttz.ozon4j.model.fbs.Postingv3PostingMultiBoxQtySetV3Response;
import io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsListRequest;
import io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsListResponse;
import io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsUnfulfilledListRequest;
import io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsUnfulfilledListResponse;
import io.github.syttz.ozon4j.model.fbs.V1CreateLabelBatchRequest;
import io.github.syttz.ozon4j.model.fbs.V1CreateLabelBatchResponse;
import io.github.syttz.ozon4j.model.fbs.V1GetEtgbRequest;
import io.github.syttz.ozon4j.model.fbs.V1GetEtgbResponse;
import io.github.syttz.ozon4j.model.fbs.V1GetLabelBatchRequest;
import io.github.syttz.ozon4j.model.fbs.V1GetLabelBatchResponse;
import io.github.syttz.ozon4j.model.fbs.V1GetRestrictionsRequest;
import io.github.syttz.ozon4j.model.fbs.V1GetRestrictionsResponse;
import io.github.syttz.ozon4j.model.fbs.V1PostingFBSPickupCodeVerifyRequest;
import io.github.syttz.ozon4j.model.fbs.V1PostingFBSPickupCodeVerifyResponse;
import io.github.syttz.ozon4j.model.fbs.V1PostingUnpaidLegalProductListRequest;
import io.github.syttz.ozon4j.model.fbs.V1PostingUnpaidLegalProductListResponse;
import io.github.syttz.ozon4j.model.fbs.V2CreateLabelBatchResponse;
import io.github.syttz.ozon4j.model.fbs.V2FbsPostingProductCountryListRequest;
import io.github.syttz.ozon4j.model.fbs.V2FbsPostingProductCountryListResponse;
import io.github.syttz.ozon4j.model.fbs.V2FbsPostingProductCountrySetRequest;
import io.github.syttz.ozon4j.model.fbs.V2FbsPostingProductCountrySetResponse;
import io.github.syttz.ozon4j.model.fbs.V2FbsPostingResponse;
import io.github.syttz.ozon4j.model.fbs.V2MovePostingToAwaitingDeliveryRequest;
import io.github.syttz.ozon4j.model.fbs.V3GetFbsPostingListResponseV3;
import io.github.syttz.ozon4j.model.fbs.V3GetFbsPostingResponseV3;
import java.io.IOException;

/**
 * FBS 相关接口（由 paths 生成）
 *
 * 共 25 个同步方法，失败抛 OzonErrorException。
 */
public interface FBSApi {

    /**
     * Список необработанных отправлений
     *
     * POST /v3/posting/fbs/unfulfilled/list
     */
    Postingv3GetFbsPostingUnfulfilledListResponse getFbsPostingUnfulfilledList(Postingv3GetFbsPostingUnfulfilledListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список необработанных отправлений
     *
     * POST /v4/posting/fbs/unfulfilled/list
     */
    Postingv4PostingFbsUnfulfilledListResponse postingFbsUnfulfilledList(Postingv4PostingFbsUnfulfilledListRequest request) throws OzonErrorException, IOException;

    /**
     * Список отправлений
     *
     * POST /v3/posting/fbs/list
     */
    V3GetFbsPostingListResponseV3 getFbsPostingListV3(Postingv3GetFbsPostingListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список отправлений
     *
     * POST /v4/posting/fbs/list
     */
    Postingv4PostingFbsListResponse postingFbsList(Postingv4PostingFbsListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию об отправлении по идентификатору
     *
     * POST /v3/posting/fbs/get
     */
    V3GetFbsPostingResponseV3 getFbsPostingV3(Postingv3GetFbsPostingRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию об отправлении по штрихкоду
     *
     * POST /v2/posting/fbs/get-by-barcode
     */
    V2FbsPostingResponse getFbsPostingByBarcode(PostingGetFbsPostingByBarcodeRequest request) throws OzonErrorException, IOException;

    /**
     * Указать количество коробок для многокоробочных отправлений
     *
     * POST /v3/posting/multiboxqty/set
     */
    Postingv3PostingMultiBoxQtySetV3Response postingMultiBoxQtySetV3(Postingv3PostingMultiBoxQtySetV3Request request) throws OzonErrorException, IOException;

    /**
     * Список доступных стран-изготовителей
     *
     * POST /v2/posting/fbs/product/country/list
     */
    V2FbsPostingProductCountryListResponse listCountryProductFbsPostingV2(V2FbsPostingProductCountryListRequest request) throws OzonErrorException, IOException;

    /**
     * Добавить информацию о стране-изготовителе товара
     *
     * POST /v2/posting/fbs/product/country/set
     */
    V2FbsPostingProductCountrySetResponse setCountryProductFbsPostingV2(V2FbsPostingProductCountrySetRequest request) throws OzonErrorException, IOException;

    /**
     * Получить ограничения пункта приёма
     *
     * POST /v1/posting/fbs/restrictions
     */
    V1GetRestrictionsResponse getRestrictions(V1GetRestrictionsRequest request) throws OzonErrorException, IOException;

    /**
     * Напечатать этикетку
     *
     * POST /v2/posting/fbs/package-label
     *
     * 二进制响应（如 PDF/PNG），以 Base64 文本返回。
     */
    String postingFBSPackageLabel(PostingPostingFBSPackageLabelRequest request) throws OzonErrorException, IOException;

    /**
     * Создать задание на выгрузку этикеток
     *
     * POST /v1/posting/fbs/package-label/create
     */
    V1CreateLabelBatchResponse createLabelBatch(V1CreateLabelBatchRequest request) throws OzonErrorException, IOException;

    /**
     * Создать задание на формирование этикеток
     *
     * POST /v2/posting/fbs/package-label/create
     */
    V2CreateLabelBatchResponse createLabelBatchV2(V1CreateLabelBatchRequest request) throws OzonErrorException, IOException;

    /**
     * Создать задание на формирование этикеток
     *
     * POST /v3/posting/fbs/package-label/create
     */
    Postingv3PostingFbsPackageLabelCreateResponse postingFbsPackageLabelCreate(Postingv3PostingFbsPackageLabelCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Получить файл с этикетками
     *
     * POST /v1/posting/fbs/package-label/get
     */
    V1GetLabelBatchResponse getLabelBatch(V1GetLabelBatchRequest request) throws OzonErrorException, IOException;

    /**
     * Получить файл с этикетками
     *
     * POST /v2/posting/fbs/package-label/get
     */
    Postingv2PostingFbsPackageLabelGetResponse postingFbsPackageLabelGet(Postingv2PostingFbsPackageLabelGetRequest request) throws OzonErrorException, IOException;

    /**
     * Причины отмены отправления
     *
     * POST /v1/posting/fbs/cancel-reason
     */
    PostingCancelReasonResponse getPostingFbsCancelReasonV1(PostingCancelReasonRequest request) throws OzonErrorException, IOException;

    /**
     * Причины отмены отправлений
     *
     * POST /v2/posting/fbs/cancel-reason/list
     */
    PostingCancelReasonListResponse getPostingFbsCancelReasonList() throws OzonErrorException, IOException;

    /**
     * Отменить отправку некоторых товаров в отправлении
     *
     * POST /v2/posting/fbs/product/cancel
     */
    PostingPostingProductCancelResponse cancelFbsPostingProduct(PostingPostingProductCancelRequest request) throws OzonErrorException, IOException;

    /**
     * Отменить отправление
     *
     * POST /v2/posting/fbs/cancel
     */
    PostingBooleanResponse cancelFbsPosting(PostingCancelFbsPostingRequest request) throws OzonErrorException, IOException;

    /**
     * Открыть спор по отправлению
     *
     * POST /v2/posting/fbs/arbitration
     */
    PostingBooleanResponse moveFbsPostingToArbitration(PostingMovePostingRequest request) throws OzonErrorException, IOException;

    /**
     * Передать отправление к отгрузке
     *
     * POST /v2/posting/fbs/awaiting-delivery
     */
    PostingBooleanResponse moveFbsPostingToAwaitingDelivery(V2MovePostingToAwaitingDeliveryRequest request) throws OzonErrorException, IOException;

    /**
     * Проверить код курьера
     *
     * POST /v1/posting/fbs/pick-up-code/verify
     */
    V1PostingFBSPickupCodeVerifyResponse postingFBSPickupCodeVerify(V1PostingFBSPickupCodeVerifyRequest request) throws OzonErrorException, IOException;

    /**
     * Таможенные декларации ETGB
     *
     * POST /v1/posting/global/etgb
     */
    V1GetEtgbResponse getEtgb(V1GetEtgbRequest request) throws OzonErrorException, IOException;

    /**
     * Список неоплаченных товаров, заказанных юридическими лицами
     *
     * POST /v1/posting/unpaid-legal/product/list
     */
    V1PostingUnpaidLegalProductListResponse unpaidLegalProductList(V1PostingUnpaidLegalProductListRequest request) throws OzonErrorException, IOException;

}
