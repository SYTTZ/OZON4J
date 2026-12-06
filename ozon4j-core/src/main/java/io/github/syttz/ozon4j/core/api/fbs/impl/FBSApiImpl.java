package io.github.syttz.ozon4j.core.api.fbs.impl;

import io.github.syttz.ozon4j.core.api.fbs.FBSApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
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
 * FBSApi 的默认实现（OkHttp 异步）
 */
public class FBSApiImpl implements FBSApi {

    private final OzonHttpClient httpClient;

    public FBSApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public Postingv3GetFbsPostingUnfulfilledListResponse getFbsPostingUnfulfilledList(Postingv3GetFbsPostingUnfulfilledListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.Postingv3GetFbsPostingUnfulfilledListResponse.class).execute("/v3/posting/fbs/unfulfilled/list", request);
    }

    @Override
    public Postingv4PostingFbsUnfulfilledListResponse postingFbsUnfulfilledList(Postingv4PostingFbsUnfulfilledListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsUnfulfilledListResponse.class).execute("/v4/posting/fbs/unfulfilled/list", request);
    }

    @Override
    public V3GetFbsPostingListResponseV3 getFbsPostingListV3(Postingv3GetFbsPostingListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.V3GetFbsPostingListResponseV3.class).execute("/v3/posting/fbs/list", request);
    }

    @Override
    public Postingv4PostingFbsListResponse postingFbsList(Postingv4PostingFbsListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.Postingv4PostingFbsListResponse.class).execute("/v4/posting/fbs/list", request);
    }

    @Override
    public V3GetFbsPostingResponseV3 getFbsPostingV3(Postingv3GetFbsPostingRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.V3GetFbsPostingResponseV3.class).execute("/v3/posting/fbs/get", request);
    }

    @Override
    public V2FbsPostingResponse getFbsPostingByBarcode(PostingGetFbsPostingByBarcodeRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.V2FbsPostingResponse.class).execute("/v2/posting/fbs/get-by-barcode", request);
    }

    @Override
    public Postingv3PostingMultiBoxQtySetV3Response postingMultiBoxQtySetV3(Postingv3PostingMultiBoxQtySetV3Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.Postingv3PostingMultiBoxQtySetV3Response.class).execute("/v3/posting/multiboxqty/set", request);
    }

    @Override
    public V2FbsPostingProductCountryListResponse listCountryProductFbsPostingV2(V2FbsPostingProductCountryListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.V2FbsPostingProductCountryListResponse.class).execute("/v2/posting/fbs/product/country/list", request);
    }

    @Override
    public V2FbsPostingProductCountrySetResponse setCountryProductFbsPostingV2(V2FbsPostingProductCountrySetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.V2FbsPostingProductCountrySetResponse.class).execute("/v2/posting/fbs/product/country/set", request);
    }

    @Override
    public V1GetRestrictionsResponse getRestrictions(V1GetRestrictionsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.V1GetRestrictionsResponse.class).execute("/v1/posting/fbs/restrictions", request);
    }

    @Override
    public String postingFBSPackageLabel(PostingPostingFBSPackageLabelRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(String.class).execute("/v2/posting/fbs/package-label", request);
    }

    @Override
    public V1CreateLabelBatchResponse createLabelBatch(V1CreateLabelBatchRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.V1CreateLabelBatchResponse.class).execute("/v1/posting/fbs/package-label/create", request);
    }

    @Override
    public V2CreateLabelBatchResponse createLabelBatchV2(V1CreateLabelBatchRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.V2CreateLabelBatchResponse.class).execute("/v2/posting/fbs/package-label/create", request);
    }

    @Override
    public Postingv3PostingFbsPackageLabelCreateResponse postingFbsPackageLabelCreate(Postingv3PostingFbsPackageLabelCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.Postingv3PostingFbsPackageLabelCreateResponse.class).execute("/v3/posting/fbs/package-label/create", request);
    }

    @Override
    public V1GetLabelBatchResponse getLabelBatch(V1GetLabelBatchRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.V1GetLabelBatchResponse.class).execute("/v1/posting/fbs/package-label/get", request);
    }

    @Override
    public Postingv2PostingFbsPackageLabelGetResponse postingFbsPackageLabelGet(Postingv2PostingFbsPackageLabelGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.Postingv2PostingFbsPackageLabelGetResponse.class).execute("/v2/posting/fbs/package-label/get", request);
    }

    @Override
    public PostingCancelReasonResponse getPostingFbsCancelReasonV1(PostingCancelReasonRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.PostingCancelReasonResponse.class).execute("/v1/posting/fbs/cancel-reason", request);
    }

    @Override
    public PostingCancelReasonListResponse getPostingFbsCancelReasonList() throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.PostingCancelReasonListResponse.class).execute("/v2/posting/fbs/cancel-reason/list", null);
    }

    @Override
    public PostingPostingProductCancelResponse cancelFbsPostingProduct(PostingPostingProductCancelRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.PostingPostingProductCancelResponse.class).execute("/v2/posting/fbs/product/cancel", request);
    }

    @Override
    public PostingBooleanResponse cancelFbsPosting(PostingCancelFbsPostingRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.PostingBooleanResponse.class).execute("/v2/posting/fbs/cancel", request);
    }

    @Override
    public PostingBooleanResponse moveFbsPostingToArbitration(PostingMovePostingRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.PostingBooleanResponse.class).execute("/v2/posting/fbs/arbitration", request);
    }

    @Override
    public PostingBooleanResponse moveFbsPostingToAwaitingDelivery(V2MovePostingToAwaitingDeliveryRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.PostingBooleanResponse.class).execute("/v2/posting/fbs/awaiting-delivery", request);
    }

    @Override
    public V1PostingFBSPickupCodeVerifyResponse postingFBSPickupCodeVerify(V1PostingFBSPickupCodeVerifyRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.V1PostingFBSPickupCodeVerifyResponse.class).execute("/v1/posting/fbs/pick-up-code/verify", request);
    }

    @Override
    public V1GetEtgbResponse getEtgb(V1GetEtgbRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.V1GetEtgbResponse.class).execute("/v1/posting/global/etgb", request);
    }

    @Override
    public V1PostingUnpaidLegalProductListResponse unpaidLegalProductList(V1PostingUnpaidLegalProductListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.fbs.V1PostingUnpaidLegalProductListResponse.class).execute("/v1/posting/unpaid-legal/product/list", request);
    }

}
