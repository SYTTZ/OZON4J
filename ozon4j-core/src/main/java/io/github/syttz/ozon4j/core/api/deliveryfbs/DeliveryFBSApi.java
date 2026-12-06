package io.github.syttz.ozon4j.core.api.deliveryfbs;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.deliveryfbs.CarriageCarriageGetRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.CarriageCarriageGetResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.PostingPostingFBSActCheckStatusRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.PostingPostingFBSActCheckStatusResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.PostingPostingFBSActCreateRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.PostingPostingFBSActCreateResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.PostingPostingFBSActGetContainerLabelsRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.PostingPostingFBSGetActRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.Postingv1GetCarriageAvailableListRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.Postingv1GetCarriageAvailableListResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyCarriagePostingListRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyCarriagePostingListResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyCarriageProductListRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyCarriageProductListResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyFbsPostingListRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyFbsPostingListResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyFbsProductListRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.V1AssemblyFbsProductListResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageActDiscrepancyPDFRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageActDiscrepancyPDFResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageApproveRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageApproveResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCancelRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCancelResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCourierContactGetRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCourierContactGetResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCourierContactSetRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCreateRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageCreateResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageDeliveryListRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageDeliveryListResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageEttnStatusRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.V1CarriageEttnStatusResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.V1PostingFbsProductTraceableAttributeRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.V1PostingFbsProductTraceableAttributeResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.V1PostingFbsSplitResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.V1PostingFbsTraceableSplitRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.V1PostingFbsTraceableSplitResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.V1SetPostingsRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.V1SetPostingsResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.V2CarriageDeliveryListV2Request;
import io.github.syttz.ozon4j.model.deliveryfbs.V2CarriageDeliveryListV2Response;
import io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSActGetPostingsRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSActGetPostingsResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSActListRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSActListResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSDigitalActCheckStatusRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSDigitalActCheckStatusResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSGetBarcodeRequest;
import io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSGetBarcodeTextResponse;
import io.github.syttz.ozon4j.model.deliveryfbs.V2PostingFBSGetDigitalActRequest;
import java.io.IOException;

/**
 * DeliveryFBS 相关接口（由 paths 生成）
 *
 * 共 29 个同步方法，失败抛 OzonErrorException。
 */
public interface DeliveryFBSApi {

    /**
     * Создание отгрузки
     *
     * POST /v1/carriage/create
     */
    V1CarriageCreateResponse carriageCreate(V1CarriageCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Подтверждение отгрузки
     *
     * POST /v1/carriage/approve
     */
    V1CarriageApproveResponse carriageApprove(V1CarriageApproveRequest request) throws OzonErrorException, IOException;

    /**
     * Изменение состава отгрузки
     *
     * POST /v1/carriage/set-postings
     */
    V1SetPostingsResponse setPostings(V1SetPostingsRequest request) throws OzonErrorException, IOException;

    /**
     * Удаление отгрузки
     *
     * POST /v1/carriage/cancel
     */
    V1CarriageCancelResponse carriageCancel(V1CarriageCancelRequest request) throws OzonErrorException, IOException;

    /**
     * Список методов доставки и отгрузок
     *
     * POST /v1/carriage/delivery/list
     */
    V1CarriageDeliveryListResponse carriageDeliveryList(V1CarriageDeliveryListRequest request) throws OzonErrorException, IOException;

    /**
     * Список методов доставки и отгрузок
     *
     * POST /v2/carriage/delivery/list
     */
    V2CarriageDeliveryListV2Response carriageDeliveryListV2(V2CarriageDeliveryListV2Request request) throws OzonErrorException, IOException;

    /**
     * Подтвердить отгрузку и создать документы
     *
     * POST /v2/posting/fbs/act/create
     */
    PostingPostingFBSActCreateResponse postingFBSActCreate(PostingPostingFBSActCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Список доступных перевозок
     *
     * POST /v1/posting/carriage-available/list
     */
    Postingv1GetCarriageAvailableListResponse getCarriageAvailableList(Postingv1GetCarriageAvailableListRequest request) throws OzonErrorException, IOException;

    /**
     * Информация о перевозке
     *
     * POST /v1/carriage/get
     */
    CarriageCarriageGetResponse carriageGet(CarriageCarriageGetRequest request) throws OzonErrorException, IOException;

    /**
     * Добавить или обновить контактные данные продавца для курьера
     *
     * POST /v1/carriage/courier-contact/set
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty carriageCourierContactSet(V1CarriageCourierContactSetRequest request) throws OzonErrorException, IOException;

    /**
     * Получить контактные данные продавца для курьера
     *
     * POST /v1/carriage/courier-contact/get
     */
    V1CarriageCourierContactGetResponse carriageCourierContactGet(V1CarriageCourierContactGetRequest request) throws OzonErrorException, IOException;

    /**
     * Разделить заказ на отправления без сборки
     *
     * POST /v1/posting/fbs/split
     */
    V1PostingFbsSplitResponse fbsSplit() throws OzonErrorException, IOException;

    /**
     * Список отправлений в акте
     *
     * POST /v2/posting/fbs/act/get-postings
     */
    V2PostingFBSActGetPostingsResponse actPostingList(V2PostingFBSActGetPostingsRequest request) throws OzonErrorException, IOException;

    /**
     * Этикетки для грузового места
     *
     * POST /v2/posting/fbs/act/get-container-labels
     *
     * 二进制响应（如 PDF/PNG），以 Base64 文本返回。
     */
    String postingFBSActGetContainerLabels(PostingPostingFBSActGetContainerLabelsRequest request) throws OzonErrorException, IOException;

    /**
     * Штрихкод для отгрузки отправления
     *
     * POST /v2/posting/fbs/act/get-barcode
     *
     * 二进制响应（如 PDF/PNG），以 Base64 文本返回。
     */
    String postingFBSGetBarcode(V2PostingFBSGetBarcodeRequest request) throws OzonErrorException, IOException;

    /**
     * Значение штрихкода для отгрузки отправления
     *
     * POST /v2/posting/fbs/act/get-barcode/text
     */
    V2PostingFBSGetBarcodeTextResponse postingFBSGetBarcodeText(V2PostingFBSGetBarcodeRequest request) throws OzonErrorException, IOException;

    /**
     * Статус формирования накладной
     *
     * POST /v2/posting/fbs/digital/act/check-status
     */
    V2PostingFBSDigitalActCheckStatusResponse postingFBSDigitalActCheckStatus(V2PostingFBSDigitalActCheckStatusRequest request) throws OzonErrorException, IOException;

    /**
     * Получить PDF c документами
     *
     * POST /v2/posting/fbs/act/get-pdf
     *
     * 二进制响应（如 PDF/PNG），以 Base64 文本返回。
     */
    String postingFBSGetAct(PostingPostingFBSGetActRequest request) throws OzonErrorException, IOException;

    /**
     * Получить акт о расхождениях по отгрузке FBS
     *
     * POST /v1/carriage/act-discrepancy/pdf
     */
    V1CarriageActDiscrepancyPDFResponse carriageActDiscrepancyPDF(V1CarriageActDiscrepancyPDFRequest request) throws OzonErrorException, IOException;

    /**
     * Список актов по отгрузкам
     *
     * POST /v2/posting/fbs/act/list
     */
    V2PostingFBSActListResponse fbsActList(V2PostingFBSActListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить лист отгрузки по перевозке
     *
     * POST /v2/posting/fbs/digital/act/get-pdf
     *
     * 二进制响应（如 PDF/PNG），以 Base64 文本返回。
     */
    String postingFBSGetDigitalAct(V2PostingFBSGetDigitalActRequest request) throws OzonErrorException, IOException;

    /**
     * Статус отгрузки и документов
     *
     * POST /v2/posting/fbs/act/check-status
     */
    PostingPostingFBSActCheckStatusResponse postingFBSActCheckStatus(PostingPostingFBSActCheckStatusRequest request) throws OzonErrorException, IOException;

    /**
     * Разделить отправление с прослеживаемыми товарами
     *
     * POST /v1/posting/fbs/traceable/split
     */
    V1PostingFbsTraceableSplitResponse postingFbsTraceableSplit(V1PostingFbsTraceableSplitRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список незаполненных атрибутов для прослеживаемых товаров
     *
     * POST /v1/posting/fbs/product/traceable/attribute
     */
    V1PostingFbsProductTraceableAttributeResponse postingFbsProductTraceableAttribute(V1PostingFbsProductTraceableAttributeRequest request) throws OzonErrorException, IOException;

    /**
     * Получить статус проверки электронной ТТН на прослеживаемой перевозке FBS
     *
     * POST /v1/carriage/ettn/status
     */
    V1CarriageEttnStatusResponse carriageEttnStatus(V1CarriageEttnStatusRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список отправлений в отгрузке
     *
     * POST /v1/assembly/carriage/posting/list
     */
    V1AssemblyCarriagePostingListResponse assemblyCarriagePostingList(V1AssemblyCarriagePostingListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список товаров в отгрузке
     *
     * POST /v1/assembly/carriage/product/list
     */
    V1AssemblyCarriageProductListResponse assemblyCarriageProductList(V1AssemblyCarriageProductListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список отправлений
     *
     * POST /v1/assembly/fbs/posting/list
     */
    V1AssemblyFbsPostingListResponse assemblyFbsPostingList(V1AssemblyFbsPostingListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список товаров в отправлениях
     *
     * POST /v1/assembly/fbs/product/list
     */
    V1AssemblyFbsProductListResponse assemblyFbsProductList(V1AssemblyFbsProductListRequest request) throws OzonErrorException, IOException;

}
