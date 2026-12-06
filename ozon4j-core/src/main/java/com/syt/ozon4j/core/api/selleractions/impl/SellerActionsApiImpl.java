package com.syt.ozon4j.core.api.selleractions.impl;

import com.syt.ozon4j.core.api.selleractions.SellerActionsApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.selleractions.V1SellerActionsArchiveRequest;
import com.syt.ozon4j.model.selleractions.V1SellerActionsChangeActivityRequest;
import com.syt.ozon4j.model.selleractions.V1SellerActionsCreateDiscountRequest;
import com.syt.ozon4j.model.selleractions.V1SellerActionsCreateDiscountResponse;
import com.syt.ozon4j.model.selleractions.V1SellerActionsCreateDiscountWithConditionRequest;
import com.syt.ozon4j.model.selleractions.V1SellerActionsCreateDiscountWithConditionResponse;
import com.syt.ozon4j.model.selleractions.V1SellerActionsCreateInstallmentRequest;
import com.syt.ozon4j.model.selleractions.V1SellerActionsCreateInstallmentResponse;
import com.syt.ozon4j.model.selleractions.V1SellerActionsCreateMultiLevelDiscountRequest;
import com.syt.ozon4j.model.selleractions.V1SellerActionsCreateMultiLevelDiscountResponse;
import com.syt.ozon4j.model.selleractions.V1SellerActionsCreateVoucherRequest;
import com.syt.ozon4j.model.selleractions.V1SellerActionsCreateVoucherResponse;
import com.syt.ozon4j.model.selleractions.V1SellerActionsListRequest;
import com.syt.ozon4j.model.selleractions.V1SellerActionsListResponse;
import com.syt.ozon4j.model.selleractions.V1SellerActionsProductsAddRequest;
import com.syt.ozon4j.model.selleractions.V1SellerActionsProductsCandidatesRequest;
import com.syt.ozon4j.model.selleractions.V1SellerActionsProductsCandidatesResponse;
import com.syt.ozon4j.model.selleractions.V1SellerActionsProductsDeleteRequest;
import com.syt.ozon4j.model.selleractions.V1SellerActionsProductsListRequest;
import com.syt.ozon4j.model.selleractions.V1SellerActionsProductsListResponse;
import com.syt.ozon4j.model.selleractions.V1SellerActionsUpdateDiscountRequest;
import com.syt.ozon4j.model.selleractions.V1SellerActionsUpdateDiscountWithConditionRequest;
import com.syt.ozon4j.model.selleractions.V1SellerActionsUpdateInstallmentRequest;
import com.syt.ozon4j.model.selleractions.V1SellerActionsUpdateMultiLevelDiscountRequest;
import com.syt.ozon4j.model.selleractions.V1SellerActionsUpdateVoucherRequest;
import com.syt.ozon4j.model.selleractions.V1SellerActionsVoucherGetRequest;
import com.syt.ozon4j.model.selleractions.V1SellerActionsVoucherGetResponse;
import java.io.IOException;

/**
 * SellerActionsApi 的默认实现（OkHttp 异步）
 */
public class SellerActionsApiImpl implements SellerActionsApi {

    private final OzonHttpClient httpClient;

    public SellerActionsApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1SellerActionsCreateDiscountResponse sellerActionsCreateDiscount(V1SellerActionsCreateDiscountRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.selleractions.V1SellerActionsCreateDiscountResponse.class).execute("/v1/seller-actions/create/discount", request);
    }

    @Override
    public V1SellerActionsCreateDiscountWithConditionResponse sellerActionsCreateDiscountWithCondition(V1SellerActionsCreateDiscountWithConditionRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.selleractions.V1SellerActionsCreateDiscountWithConditionResponse.class).execute("/v1/seller-actions/create/discount-with-condition", request);
    }

    @Override
    public V1SellerActionsCreateInstallmentResponse sellerActionsCreateInstallment(V1SellerActionsCreateInstallmentRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.selleractions.V1SellerActionsCreateInstallmentResponse.class).execute("/v1/seller-actions/create/installment", request);
    }

    @Override
    public V1SellerActionsCreateMultiLevelDiscountResponse sellerActionsCreateMultiLevelDiscount(V1SellerActionsCreateMultiLevelDiscountRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.selleractions.V1SellerActionsCreateMultiLevelDiscountResponse.class).execute("/v1/seller-actions/create/multi-level-discount", request);
    }

    @Override
    public V1SellerActionsCreateVoucherResponse sellerActionsCreateVoucher(V1SellerActionsCreateVoucherRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.selleractions.V1SellerActionsCreateVoucherResponse.class).execute("/v1/seller-actions/create/voucher", request);
    }

    @Override
    public OzonHttpClient.Empty sellerActionsUpdateDiscount(V1SellerActionsUpdateDiscountRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/seller-actions/update/discount", request);
    }

    @Override
    public OzonHttpClient.Empty sellerActionsUpdateDiscountWithCondition(V1SellerActionsUpdateDiscountWithConditionRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/seller-actions/update/discount-with-condition", request);
    }

    @Override
    public OzonHttpClient.Empty sellerActionsUpdateInstallment(V1SellerActionsUpdateInstallmentRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/seller-actions/update/installment", request);
    }

    @Override
    public OzonHttpClient.Empty sellerActionsUpdateMultiLevelDiscount(V1SellerActionsUpdateMultiLevelDiscountRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/seller-actions/update/multi-level-discount", request);
    }

    @Override
    public OzonHttpClient.Empty sellerActionsUpdateVoucher(V1SellerActionsUpdateVoucherRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/seller-actions/update/voucher", request);
    }

    @Override
    public OzonHttpClient.Empty sellerActionsProductsAdd(V1SellerActionsProductsAddRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/seller-actions/products/add", request);
    }

    @Override
    public V1SellerActionsProductsCandidatesResponse sellerActionsProductsCandidates(V1SellerActionsProductsCandidatesRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.selleractions.V1SellerActionsProductsCandidatesResponse.class).execute("/v1/seller-actions/products/candidates", request);
    }

    @Override
    public OzonHttpClient.Empty sellerActionsProductsDelete(V1SellerActionsProductsDeleteRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/seller-actions/products/delete", request);
    }

    @Override
    public V1SellerActionsProductsListResponse sellerActionsProductsList(V1SellerActionsProductsListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.selleractions.V1SellerActionsProductsListResponse.class).execute("/v1/seller-actions/products/list", request);
    }

    @Override
    public OzonHttpClient.Empty sellerActionsArchive(V1SellerActionsArchiveRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/seller-actions/archive", request);
    }

    @Override
    public OzonHttpClient.Empty sellerActionsChangeActivity(V1SellerActionsChangeActivityRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(OzonHttpClient.Empty.class).execute("/v1/seller-actions/change-activity", request);
    }

    @Override
    public V1SellerActionsListResponse sellerActionsList(V1SellerActionsListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.selleractions.V1SellerActionsListResponse.class).execute("/v1/seller-actions/list", request);
    }

    @Override
    public V1SellerActionsVoucherGetResponse sellerActionsVoucherGet(V1SellerActionsVoucherGetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.selleractions.V1SellerActionsVoucherGetResponse.class).execute("/v1/seller-actions/voucher/get", request);
    }

}
