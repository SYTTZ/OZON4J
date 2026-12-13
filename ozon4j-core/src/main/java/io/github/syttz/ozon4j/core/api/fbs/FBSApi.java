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
     * 未经过处理的发送列表
     *
     * POST /v3/posting/fbs/unfulfilled/list
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：已被 /v4/posting/fbs/unfulfilled/list 取代。
     *
     * @deprecated 已被 /v4/posting/fbs/unfulfilled/list 取代，该接口在服务端已返回 404，请改用替代版本。
     */
    Postingv3GetFbsPostingUnfulfilledListResponse getFbsPostingUnfulfilledList(Postingv3GetFbsPostingUnfulfilledListRequest request) throws OzonErrorException, IOException;

    /**
     * 获取未经处理的发送列表
     *
     * POST /v4/posting/fbs/unfulfilled/list
     */
    Postingv4PostingFbsUnfulfilledListResponse postingFbsUnfulfilledList(Postingv4PostingFbsUnfulfilledListRequest request) throws OzonErrorException, IOException;

    /**
     * 发送列表
     *
     * POST /v3/posting/fbs/list
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：已被 /v4/posting/fbs/list 取代。
     *
     * @deprecated 已被 /v4/posting/fbs/list 取代，该接口在服务端已返回 404，请改用替代版本。
     */
    V3GetFbsPostingListResponseV3 getFbsPostingListV3(Postingv3GetFbsPostingListRequest request) throws OzonErrorException, IOException;

    /**
     * 获取发送列表
     *
     * POST /v4/posting/fbs/list
     */
    Postingv4PostingFbsListResponse postingFbsList(Postingv4PostingFbsListRequest request) throws OzonErrorException, IOException;

    /**
     * 通过身份标识符获取发送信息
     *
     * POST /v3/posting/fbs/get
     */
    V3GetFbsPostingResponseV3 getFbsPostingV3(Postingv3GetFbsPostingRequest request) throws OzonErrorException, IOException;

    /**
     * 通过字符串发送信息
     *
     * POST /v2/posting/fbs/get-by-barcode
     */
    V2FbsPostingResponse getFbsPostingByBarcode(PostingGetFbsPostingByBarcodeRequest request) throws OzonErrorException, IOException;

    /**
     * 显示多的箱数
     *
     * POST /v3/posting/multiboxqty/set
     */
    Postingv3PostingMultiBoxQtySetV3Response postingMultiBoxQtySetV3(Postingv3PostingMultiBoxQtySetV3Request request) throws OzonErrorException, IOException;

    /**
     * 可用的制造国列表
     *
     * POST /v2/posting/fbs/product/country/list
     */
    V2FbsPostingProductCountryListResponse listCountryProductFbsPostingV2(V2FbsPostingProductCountryListRequest request) throws OzonErrorException, IOException;

    /**
     * 添加有关制造商国家的信息
     *
     * POST /v2/posting/fbs/product/country/set
     */
    V2FbsPostingProductCountrySetResponse setCountryProductFbsPostingV2(V2FbsPostingProductCountrySetRequest request) throws OzonErrorException, IOException;

    /**
     * 获取接收点的限制
     *
     * POST /v1/posting/fbs/restrictions
     */
    V1GetRestrictionsResponse getRestrictions(V1GetRestrictionsRequest request) throws OzonErrorException, IOException;

    /**
     * 打印标签
     *
     * POST /v2/posting/fbs/package-label
     */
    byte[] postingFBSPackageLabel(PostingPostingFBSPackageLabelRequest request) throws OzonErrorException, IOException;

    /**
     * 创建一个下载标签的任务
     *
     * POST /v1/posting/fbs/package-label/create
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：已被 /v3/posting/fbs/package-label/create 取代。
     *
     * @deprecated 已被 /v3/posting/fbs/package-label/create 取代，该接口在服务端已返回 404，请改用替代版本。
     */
    V1CreateLabelBatchResponse createLabelBatch(V1CreateLabelBatchRequest request) throws OzonErrorException, IOException;

    /**
     * 创建标签的任务
     *
     * POST /v2/posting/fbs/package-label/create
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：已被 /v3/posting/fbs/package-label/create 取代。
     *
     * @deprecated 已被 /v3/posting/fbs/package-label/create 取代，该接口在服务端已返回 404，请改用替代版本。
     */
    V2CreateLabelBatchResponse createLabelBatchV2(V1CreateLabelBatchRequest request) throws OzonErrorException, IOException;

    /**
     * 创建标签的任务
     *
     * POST /v3/posting/fbs/package-label/create
     */
    Postingv3PostingFbsPackageLabelCreateResponse postingFbsPackageLabelCreate(Postingv3PostingFbsPackageLabelCreateRequest request) throws OzonErrorException, IOException;

    /**
     * 获取标签文件
     *
     * POST /v1/posting/fbs/package-label/get
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：已被 /v2/posting/fbs/package-label/get 取代。
     *
     * @deprecated 已被 /v2/posting/fbs/package-label/get 取代，该接口在服务端已返回 404，请改用替代版本。
     */
    V1GetLabelBatchResponse getLabelBatch(V1GetLabelBatchRequest request) throws OzonErrorException, IOException;

    /**
     * 获取标签文件
     *
     * POST /v2/posting/fbs/package-label/get
     */
    Postingv2PostingFbsPackageLabelGetResponse postingFbsPackageLabelGet(Postingv2PostingFbsPackageLabelGetRequest request) throws OzonErrorException, IOException;

    /**
     * 取消发送的原因
     *
     * POST /v1/posting/fbs/cancel-reason
     */
    PostingCancelReasonResponse getPostingFbsCancelReasonV1(PostingCancelReasonRequest request) throws OzonErrorException, IOException;

    /**
     * 取消发送的原因
     *
     * POST /v2/posting/fbs/cancel-reason/list
     */
    PostingCancelReasonListResponse getPostingFbsCancelReasonList() throws OzonErrorException, IOException;

    /**
     * 取消某些商品的发送
     *
     * POST /v2/posting/fbs/product/cancel
     */
    PostingPostingProductCancelResponse cancelFbsPostingProduct(PostingPostingProductCancelRequest request) throws OzonErrorException, IOException;

    /**
     * 取消发送
     *
     * POST /v2/posting/fbs/cancel
     */
    PostingBooleanResponse cancelFbsPosting(PostingCancelFbsPostingRequest request) throws OzonErrorException, IOException;

    /**
     * 打开发送的争议
     *
     * POST /v2/posting/fbs/arbitration
     */
    PostingBooleanResponse moveFbsPostingToArbitration(PostingMovePostingRequest request) throws OzonErrorException, IOException;

    /**
     * 转发到运输
     *
     * POST /v2/posting/fbs/awaiting-delivery
     */
    PostingBooleanResponse moveFbsPostingToAwaitingDelivery(V2MovePostingToAwaitingDeliveryRequest request) throws OzonErrorException, IOException;

    /**
     * 检查邮件代码
     *
     * POST /v1/posting/fbs/pick-up-code/verify
     */
    V1PostingFBSPickupCodeVerifyResponse postingFBSPickupCodeVerify(V1PostingFBSPickupCodeVerifyRequest request) throws OzonErrorException, IOException;

    /**
     * 欧元和人民币的海关申报
     *
     * POST /v1/posting/global/etgb
     */
    V1GetEtgbResponse getEtgb(V1GetEtgbRequest request) throws OzonErrorException, IOException;

    /**
     * 法律人订购的未付款商品列表
     *
     * POST /v1/posting/unpaid-legal/product/list
     */
    V1PostingUnpaidLegalProductListResponse unpaidLegalProductList(V1PostingUnpaidLegalProductListRequest request) throws OzonErrorException, IOException;

}
