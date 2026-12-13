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
     * 创建出货
     *
     * POST /v1/carriage/create
     */
    V1CarriageCreateResponse carriageCreate(V1CarriageCreateRequest request) throws OzonErrorException, IOException;

    /**
     * 确认发货
     *
     * POST /v1/carriage/approve
     */
    V1CarriageApproveResponse carriageApprove(V1CarriageApproveRequest request) throws OzonErrorException, IOException;

    /**
     * 转载组件的变化
     *
     * POST /v1/carriage/set-postings
     */
    V1SetPostingsResponse setPostings(V1SetPostingsRequest request) throws OzonErrorException, IOException;

    /**
     * 删除发货
     *
     * POST /v1/carriage/cancel
     */
    V1CarriageCancelResponse carriageCancel(V1CarriageCancelRequest request) throws OzonErrorException, IOException;

    /**
     * 送货和发货方式列表
     *
     * POST /v1/carriage/delivery/list
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：已被 /v2/carriage/delivery/list 取代。
     *
     * @deprecated 已被 /v2/carriage/delivery/list 取代，该接口在服务端已返回 404，请改用替代版本。
     */
    V1CarriageDeliveryListResponse carriageDeliveryList(V1CarriageDeliveryListRequest request) throws OzonErrorException, IOException;

    /**
     * 送货和发货方式列表
     *
     * POST /v2/carriage/delivery/list
     */
    V2CarriageDeliveryListV2Response carriageDeliveryListV2(V2CarriageDeliveryListV2Request request) throws OzonErrorException, IOException;

    /**
     * 确认发货和创建文件
     *
     * POST /v2/posting/fbs/act/create
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：官方已下线，无同路径替代。
     *
     * @deprecated 官方已下线，无同路径替代，该接口在服务端已返回 404，请改用替代版本。
     */
    PostingPostingFBSActCreateResponse postingFBSActCreate(PostingPostingFBSActCreateRequest request) throws OzonErrorException, IOException;

    /**
     * 可用的运输列表
     *
     * POST /v1/posting/carriage-available/list
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：官方已下线，无同路径替代。
     *
     * @deprecated 官方已下线，无同路径替代，该接口在服务端已返回 404，请改用替代版本。
     */
    Postingv1GetCarriageAvailableListResponse getCarriageAvailableList(Postingv1GetCarriageAvailableListRequest request) throws OzonErrorException, IOException;

    /**
     * 运输的信息
     *
     * POST /v1/carriage/get
     */
    CarriageCarriageGetResponse carriageGet(CarriageCarriageGetRequest request) throws OzonErrorException, IOException;

    /**
     * 添加或更新卖家的邮寄联系方式
     *
     * POST /v1/carriage/courier-contact/set
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty carriageCourierContactSet(V1CarriageCourierContactSetRequest request) throws OzonErrorException, IOException;

    /**
     * 获取卖家的联系方式
     *
     * POST /v1/carriage/courier-contact/get
     */
    V1CarriageCourierContactGetResponse carriageCourierContactGet(V1CarriageCourierContactGetRequest request) throws OzonErrorException, IOException;

    /**
     * 单单分为没有装配的发货
     *
     * POST /v1/posting/fbs/split
     */
    V1PostingFbsSplitResponse fbsSplit() throws OzonErrorException, IOException;

    /**
     * 文件中的发送列表
     *
     * POST /v2/posting/fbs/act/get-postings
     */
    V2PostingFBSActGetPostingsResponse actPostingList(V2PostingFBSActGetPostingsRequest request) throws OzonErrorException, IOException;

    /**
     * 货物位置的标签
     *
     * POST /v2/posting/fbs/act/get-container-labels
     */
    byte[] postingFBSActGetContainerLabels(PostingPostingFBSActGetContainerLabelsRequest request) throws OzonErrorException, IOException;

    /**
     * 发送的行程码
     *
     * POST /v2/posting/fbs/act/get-barcode
     */
    byte[] postingFBSGetBarcode(V2PostingFBSGetBarcodeRequest request) throws OzonErrorException, IOException;

    /**
     * 发送的条码值
     *
     * POST /v2/posting/fbs/act/get-barcode/text
     */
    V2PostingFBSGetBarcodeTextResponse postingFBSGetBarcodeText(V2PostingFBSGetBarcodeRequest request) throws OzonErrorException, IOException;

    /**
     * 按形成的状态
     *
     * POST /v2/posting/fbs/digital/act/check-status
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：官方已下线，无同路径替代。
     *
     * @deprecated 官方已下线，无同路径替代，该接口在服务端已返回 404，请改用替代版本。
     */
    V2PostingFBSDigitalActCheckStatusResponse postingFBSDigitalActCheckStatus(V2PostingFBSDigitalActCheckStatusRequest request) throws OzonErrorException, IOException;

    /**
     * 获取文件中的PDF
     *
     * POST /v2/posting/fbs/act/get-pdf
     */
    byte[] postingFBSGetAct(PostingPostingFBSGetActRequest request) throws OzonErrorException, IOException;

    /**
     * 获得FBS发货差异的证明
     *
     * POST /v1/carriage/act-discrepancy/pdf
     */
    V1CarriageActDiscrepancyPDFResponse carriageActDiscrepancyPDF(V1CarriageActDiscrepancyPDFRequest request) throws OzonErrorException, IOException;

    /**
     * 发货行为列表
     *
     * POST /v2/posting/fbs/act/list
     */
    V2PostingFBSActListResponse fbsActList(V2PostingFBSActListRequest request) throws OzonErrorException, IOException;

    /**
     * 获取运输的发货单
     *
     * POST /v2/posting/fbs/digital/act/get-pdf
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：官方已下线，无同路径替代。
     *
     * @deprecated 官方已下线，无同路径替代，该接口在服务端已返回 404，请改用替代版本。
     */
    byte[] postingFBSGetDigitalAct(V2PostingFBSGetDigitalActRequest request) throws OzonErrorException, IOException;

    /**
     * 发货的状态和文件
     *
     * POST /v2/posting/fbs/act/check-status
     */
    PostingPostingFBSActCheckStatusResponse postingFBSActCheckStatus(PostingPostingFBSActCheckStatusRequest request) throws OzonErrorException, IOException;

    /**
     * 分开可追踪的货物
     *
     * POST /v1/posting/fbs/traceable/split
     */
    V1PostingFbsTraceableSplitResponse postingFbsTraceableSplit(V1PostingFbsTraceableSplitRequest request) throws OzonErrorException, IOException;

    /**
     * 获取跟踪商品未填写的属性列表
     *
     * POST /v1/posting/fbs/product/traceable/attribute
     */
    V1PostingFbsProductTraceableAttributeResponse postingFbsProductTraceableAttribute(V1PostingFbsProductTraceableAttributeRequest request) throws OzonErrorException, IOException;

    /**
     * 在FBS追踪的运输中获得电子TTN检查状态
     *
     * POST /v1/carriage/ettn/status
     */
    V1CarriageEttnStatusResponse carriageEttnStatus(V1CarriageEttnStatusRequest request) throws OzonErrorException, IOException;

    /**
     * 获取发货列表
     *
     * POST /v1/assembly/carriage/posting/list
     */
    V1AssemblyCarriagePostingListResponse assemblyCarriagePostingList(V1AssemblyCarriagePostingListRequest request) throws OzonErrorException, IOException;

    /**
     * 获取出货物清单
     *
     * POST /v1/assembly/carriage/product/list
     */
    V1AssemblyCarriageProductListResponse assemblyCarriageProductList(V1AssemblyCarriageProductListRequest request) throws OzonErrorException, IOException;

    /**
     * 获取发送列表
     *
     * POST /v1/assembly/fbs/posting/list
     */
    V1AssemblyFbsPostingListResponse assemblyFbsPostingList(V1AssemblyFbsPostingListRequest request) throws OzonErrorException, IOException;

    /**
     * 获取出货物清单
     *
     * POST /v1/assembly/fbs/product/list
     */
    V1AssemblyFbsProductListResponse assemblyFbsProductList(V1AssemblyFbsProductListRequest request) throws OzonErrorException, IOException;

}
