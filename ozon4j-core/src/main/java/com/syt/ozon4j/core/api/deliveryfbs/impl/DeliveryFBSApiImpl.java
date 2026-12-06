package com.syt.ozon4j.core.api.deliveryfbs.impl;

import com.syt.ozon4j.core.api.deliveryfbs.DeliveryFBSApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.deliveryfbs.CarriageCarriageGetRequest;
import com.syt.ozon4j.model.deliveryfbs.CarriageCarriageGetResponse;
import com.syt.ozon4j.model.deliveryfbs.PostingPostingFBSActCheckStatusRequest;
import com.syt.ozon4j.model.deliveryfbs.PostingPostingFBSActCheckStatusResponse;
import com.syt.ozon4j.model.deliveryfbs.PostingPostingFBSActCreateRequest;
import com.syt.ozon4j.model.deliveryfbs.PostingPostingFBSActCreateResponse;
import com.syt.ozon4j.model.deliveryfbs.PostingPostingFBSActGetContainerLabelsRequest;
import com.syt.ozon4j.model.deliveryfbs.PostingPostingFBSGetActRequest;
import com.syt.ozon4j.model.deliveryfbs.Postingv1GetCarriageAvailableListRequest;
import com.syt.ozon4j.model.deliveryfbs.Postingv1GetCarriageAvailableListResponse;
import com.syt.ozon4j.model.deliveryfbs.V1AssemblyCarriagePostingListRequest;
import com.syt.ozon4j.model.deliveryfbs.V1AssemblyCarriagePostingListResponse;
import com.syt.ozon4j.model.deliveryfbs.V1AssemblyCarriageProductListRequest;
import com.syt.ozon4j.model.deliveryfbs.V1AssemblyCarriageProductListResponse;
import com.syt.ozon4j.model.deliveryfbs.V1AssemblyFbsPostingListRequest;
import com.syt.ozon4j.model.deliveryfbs.V1AssemblyFbsPostingListResponse;
import com.syt.ozon4j.model.deliveryfbs.V1AssemblyFbsProductListRequest;
import com.syt.ozon4j.model.deliveryfbs.V1AssemblyFbsProductListResponse;
import com.syt.ozon4j.model.deliveryfbs.V1CarriageActDiscrepancyPDFRequest;
import com.syt.ozon4j.model.deliveryfbs.V1CarriageActDiscrepancyPDFResponse;
import com.syt.ozon4j.model.deliveryfbs.V1CarriageApproveRequest;
import com.syt.ozon4j.model.deliveryfbs.V1CarriageApproveResponse;
import com.syt.ozon4j.model.deliveryfbs.V1CarriageCancelRequest;
import com.syt.ozon4j.model.deliveryfbs.V1CarriageCancelResponse;
import com.syt.ozon4j.model.deliveryfbs.V1CarriageCourierContactGetRequest;
import com.syt.ozon4j.model.deliveryfbs.V1CarriageCourierContactGetResponse;
import com.syt.ozon4j.model.deliveryfbs.V1CarriageCourierContactSetRequest;
import com.syt.ozon4j.model.deliveryfbs.V1CarriageCreateRequest;
import com.syt.ozon4j.model.deliveryfbs.V1CarriageCreateResponse;
import com.syt.ozon4j.model.deliveryfbs.V1CarriageDeliveryListRequest;
import com.syt.ozon4j.model.deliveryfbs.V1CarriageDeliveryListResponse;
import com.syt.ozon4j.model.deliveryfbs.V1CarriageEttnStatusRequest;
import com.syt.ozon4j.model.deliveryfbs.V1CarriageEttnStatusResponse;
import com.syt.ozon4j.model.deliveryfbs.V1PostingFbsProductTraceableAttributeRequest;
import com.syt.ozon4j.model.deliveryfbs.V1PostingFbsProductTraceableAttributeResponse;
import com.syt.ozon4j.model.deliveryfbs.V1PostingFbsSplitResponse;
import com.syt.ozon4j.model.deliveryfbs.V1PostingFbsTraceableSplitRequest;
import com.syt.ozon4j.model.deliveryfbs.V1PostingFbsTraceableSplitResponse;
import com.syt.ozon4j.model.deliveryfbs.V1SetPostingsRequest;
import com.syt.ozon4j.model.deliveryfbs.V1SetPostingsResponse;
import com.syt.ozon4j.model.deliveryfbs.V2CarriageDeliveryListV2Request;
import com.syt.ozon4j.model.deliveryfbs.V2CarriageDeliveryListV2Response;
import com.syt.ozon4j.model.deliveryfbs.V2PostingFBSActGetPostingsRequest;
import com.syt.ozon4j.model.deliveryfbs.V2PostingFBSActGetPostingsResponse;
import com.syt.ozon4j.model.deliveryfbs.V2PostingFBSActListRequest;
import com.syt.ozon4j.model.deliveryfbs.V2PostingFBSActListResponse;
import com.syt.ozon4j.model.deliveryfbs.V2PostingFBSDigitalActCheckStatusRequest;
import com.syt.ozon4j.model.deliveryfbs.V2PostingFBSDigitalActCheckStatusResponse;
import com.syt.ozon4j.model.deliveryfbs.V2PostingFBSGetBarcodeRequest;
import com.syt.ozon4j.model.deliveryfbs.V2PostingFBSGetBarcodeTextResponse;
import com.syt.ozon4j.model.deliveryfbs.V2PostingFBSGetDigitalActRequest;
import java.io.IOException;

/**
 * DeliveryFBSApi 的默认实现（OkHttp 异步）
 */
public class DeliveryFBSApiImpl implements DeliveryFBSApi {

    private final OzonHttpClient httpClient;

    public DeliveryFBSApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1CarriageCreateResponse carriageCreate(V1CarriageCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.V1CarriageCreateResponse.class).execute("/v1/carriage/create", request);
    }

    @Override
    public V1CarriageApproveResponse carriageApprove(V1CarriageApproveRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.V1CarriageApproveResponse.class).execute("/v1/carriage/approve", request);
    }

    @Override
    public V1SetPostingsResponse setPostings(V1SetPostingsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.V1SetPostingsResponse.class).execute("/v1/carriage/set-postings", request);
    }

    @Override
    public V1CarriageCancelResponse carriageCancel(V1CarriageCancelRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.V1CarriageCancelResponse.class).execute("/v1/carriage/cancel", request);
    }

    @Override
    public V1CarriageDeliveryListResponse carriageDeliveryList(V1CarriageDeliveryListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.V1CarriageDeliveryListResponse.class).execute("/v1/carriage/delivery/list", request);
    }

    @Override
    public V2CarriageDeliveryListV2Response carriageDeliveryListV2(V2CarriageDeliveryListV2Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.V2CarriageDeliveryListV2Response.class).execute("/v2/carriage/delivery/list", request);
    }

    @Override
    public PostingPostingFBSActCreateResponse postingFBSActCreate(PostingPostingFBSActCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.PostingPostingFBSActCreateResponse.class).execute("/v2/posting/fbs/act/create", request);
    }

    @Override
    public Postingv1GetCarriageAvailableListResponse getCarriageAvailableList(Postingv1GetCarriageAvailableListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.Postingv1GetCarriageAvailableListResponse.class).execute("/v1/posting/carriage-available/list", request);
    }

    @Override
    public CarriageCarriageGetResponse carriageGet(CarriageCarriageGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.CarriageCarriageGetResponse.class).execute("/v1/carriage/get", request);
    }

    @Override
    public OzonHttpClient.Empty carriageCourierContactSet(V1CarriageCourierContactSetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/carriage/courier-contact/set", request);
    }

    @Override
    public V1CarriageCourierContactGetResponse carriageCourierContactGet(V1CarriageCourierContactGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.V1CarriageCourierContactGetResponse.class).execute("/v1/carriage/courier-contact/get", request);
    }

    @Override
    public V1PostingFbsSplitResponse fbsSplit() throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.V1PostingFbsSplitResponse.class).execute("/v1/posting/fbs/split", null);
    }

    @Override
    public V2PostingFBSActGetPostingsResponse actPostingList(V2PostingFBSActGetPostingsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.V2PostingFBSActGetPostingsResponse.class).execute("/v2/posting/fbs/act/get-postings", request);
    }

    @Override
    public String postingFBSActGetContainerLabels(PostingPostingFBSActGetContainerLabelsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(String.class).execute("/v2/posting/fbs/act/get-container-labels", request);
    }

    @Override
    public String postingFBSGetBarcode(V2PostingFBSGetBarcodeRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(String.class).execute("/v2/posting/fbs/act/get-barcode", request);
    }

    @Override
    public V2PostingFBSGetBarcodeTextResponse postingFBSGetBarcodeText(V2PostingFBSGetBarcodeRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.V2PostingFBSGetBarcodeTextResponse.class).execute("/v2/posting/fbs/act/get-barcode/text", request);
    }

    @Override
    public V2PostingFBSDigitalActCheckStatusResponse postingFBSDigitalActCheckStatus(V2PostingFBSDigitalActCheckStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.V2PostingFBSDigitalActCheckStatusResponse.class).execute("/v2/posting/fbs/digital/act/check-status", request);
    }

    @Override
    public String postingFBSGetAct(PostingPostingFBSGetActRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(String.class).execute("/v2/posting/fbs/act/get-pdf", request);
    }

    @Override
    public V1CarriageActDiscrepancyPDFResponse carriageActDiscrepancyPDF(V1CarriageActDiscrepancyPDFRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.V1CarriageActDiscrepancyPDFResponse.class).execute("/v1/carriage/act-discrepancy/pdf", request);
    }

    @Override
    public V2PostingFBSActListResponse fbsActList(V2PostingFBSActListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.V2PostingFBSActListResponse.class).execute("/v2/posting/fbs/act/list", request);
    }

    @Override
    public String postingFBSGetDigitalAct(V2PostingFBSGetDigitalActRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(String.class).execute("/v2/posting/fbs/digital/act/get-pdf", request);
    }

    @Override
    public PostingPostingFBSActCheckStatusResponse postingFBSActCheckStatus(PostingPostingFBSActCheckStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.PostingPostingFBSActCheckStatusResponse.class).execute("/v2/posting/fbs/act/check-status", request);
    }

    @Override
    public V1PostingFbsTraceableSplitResponse postingFbsTraceableSplit(V1PostingFbsTraceableSplitRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.V1PostingFbsTraceableSplitResponse.class).execute("/v1/posting/fbs/traceable/split", request);
    }

    @Override
    public V1PostingFbsProductTraceableAttributeResponse postingFbsProductTraceableAttribute(V1PostingFbsProductTraceableAttributeRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.V1PostingFbsProductTraceableAttributeResponse.class).execute("/v1/posting/fbs/product/traceable/attribute", request);
    }

    @Override
    public V1CarriageEttnStatusResponse carriageEttnStatus(V1CarriageEttnStatusRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.V1CarriageEttnStatusResponse.class).execute("/v1/carriage/ettn/status", request);
    }

    @Override
    public V1AssemblyCarriagePostingListResponse assemblyCarriagePostingList(V1AssemblyCarriagePostingListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.V1AssemblyCarriagePostingListResponse.class).execute("/v1/assembly/carriage/posting/list", request);
    }

    @Override
    public V1AssemblyCarriageProductListResponse assemblyCarriageProductList(V1AssemblyCarriageProductListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.V1AssemblyCarriageProductListResponse.class).execute("/v1/assembly/carriage/product/list", request);
    }

    @Override
    public V1AssemblyFbsPostingListResponse assemblyFbsPostingList(V1AssemblyFbsPostingListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.V1AssemblyFbsPostingListResponse.class).execute("/v1/assembly/fbs/posting/list", request);
    }

    @Override
    public V1AssemblyFbsProductListResponse assemblyFbsProductList(V1AssemblyFbsProductListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.deliveryfbs.V1AssemblyFbsProductListResponse.class).execute("/v1/assembly/fbs/product/list", request);
    }

}
