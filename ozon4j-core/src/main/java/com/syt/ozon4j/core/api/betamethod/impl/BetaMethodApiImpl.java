package com.syt.ozon4j.core.api.betamethod.impl;

import com.syt.ozon4j.core.api.betamethod.BetaMethodApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.betamethod.Analyticsv1AnalyticsCategoryComparisonRequest;
import com.syt.ozon4j.model.betamethod.Analyticsv1AnalyticsCategoryComparisonResponse;
import com.syt.ozon4j.model.betamethod.Analyticsv1AnalyticsDecommissionedGoodsRequest;
import com.syt.ozon4j.model.betamethod.Analyticsv1AnalyticsDecommissionedGoodsResponse;
import com.syt.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequest;
import com.syt.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponse;
import com.syt.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleItemsClustersInfoRequest;
import com.syt.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponse;
import com.syt.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleTotalRequest;
import com.syt.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleTotalResponse;
import com.syt.ozon4j.model.betamethod.Categorydescriptionv1DescriptionCategoryDependentAttributesRequest;
import com.syt.ozon4j.model.betamethod.Categorydescriptionv1DescriptionCategoryDependentAttributesResponse;
import com.syt.ozon4j.model.betamethod.Categorydescriptionv1DescriptionCategoryDependentAttributesValuesRequest;
import com.syt.ozon4j.model.betamethod.Categorydescriptionv1DescriptionCategoryDependentAttributesValuesResponse;
import com.syt.ozon4j.model.betamethod.Financev1GetFinanceAccrualByDayRequest;
import com.syt.ozon4j.model.betamethod.Financev1GetFinanceAccrualByDayResponse;
import com.syt.ozon4j.model.betamethod.Financev1GetFinanceAccrualPostingsRequest;
import com.syt.ozon4j.model.betamethod.Financev1GetFinanceAccrualPostingsResponse;
import com.syt.ozon4j.model.betamethod.Financev1GetFinanceAccrualTypesResponse;
import com.syt.ozon4j.model.betamethod.Postingv1GetFbpPostingRequest;
import com.syt.ozon4j.model.betamethod.Postingv1GetFbpPostingResponse;
import com.syt.ozon4j.model.betamethod.Postingv2PostingDigitalListRequest;
import com.syt.ozon4j.model.betamethod.Postingv2PostingDigitalListResponse;
import com.syt.ozon4j.model.betamethod.Productv1ProductMismatchesListRequest;
import com.syt.ozon4j.model.betamethod.Productv1ProductMismatchesListResponse;
import com.syt.ozon4j.model.betamethod.Productv1ProductVisibilityInfoRequest;
import com.syt.ozon4j.model.betamethod.Productv1ProductVisibilityInfoResponse;
import com.syt.ozon4j.model.betamethod.Productv1ProductVisibilitySetRequest;
import com.syt.ozon4j.model.betamethod.Productv1ProductVisibilitySetResponse;
import com.syt.ozon4j.model.betamethod.Reportv1CreateFinanceRealizationNumberPostingReportRequest;
import com.syt.ozon4j.model.betamethod.Reportv1CreateFinanceRealizationNumberPostingReportResponse;
import com.syt.ozon4j.model.betamethod.Reportv1CreateFinanceRealizationNumberReportRequest;
import com.syt.ozon4j.model.betamethod.Reportv1CreateFinanceRealizationNumberReportResponse;
import com.syt.ozon4j.model.betamethod.Reportv1ReportFinanceRealizationListRequest;
import com.syt.ozon4j.model.betamethod.Reportv1ReportFinanceRealizationListResponse;
import com.syt.ozon4j.model.betamethod.Returnv1BoxGetByBarcodeRequest;
import com.syt.ozon4j.model.betamethod.Returnv1BoxGetByBarcodeResponse;
import com.syt.ozon4j.model.betamethod.Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponse;
import com.syt.ozon4j.model.betamethod.V1AnalyticsManageStocksRequest;
import com.syt.ozon4j.model.betamethod.V1AnalyticsManageStocksResponse;
import com.syt.ozon4j.model.betamethod.V1GetFinanceBalanceV1Request;
import com.syt.ozon4j.model.betamethod.V1GetFinanceBalanceV1Response;
import com.syt.ozon4j.model.betamethod.V1GetProductStairwayDiscountByQuantityRequest;
import com.syt.ozon4j.model.betamethod.V1GetProductStairwayDiscountByQuantityResponse;
import com.syt.ozon4j.model.betamethod.V1GetSupplierReturnsSummaryReportRequest;
import com.syt.ozon4j.model.betamethod.V1GetSupplierReturnsSummaryReportResponse;
import com.syt.ozon4j.model.betamethod.V1GetSupplyReturnsSummaryReportRequest;
import com.syt.ozon4j.model.betamethod.V1GetSupplyReturnsSummaryReportResponse;
import com.syt.ozon4j.model.betamethod.V1SetProductStairwayDiscountByQuantityRequest;
import com.syt.ozon4j.model.betamethod.V1SetProductStairwayDiscountByQuantityResponse;
import com.syt.ozon4j.model.betamethod.V1WarehouseRfbsReturnPointListRequest;
import com.syt.ozon4j.model.betamethod.V1WarehouseRfbsReturnPointListResponse;
import com.syt.ozon4j.model.betamethod.V2GetDiscountTaskListV2Request;
import com.syt.ozon4j.model.betamethod.V2GetDiscountTaskListV2Response;
import java.io.IOException;

/**
 * BetaMethodApi 的默认实现（OkHttp 异步）
 */
public class BetaMethodApiImpl implements BetaMethodApi {

    private final OzonHttpClient httpClient;

    public BetaMethodApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1AnalyticsManageStocksResponse manageStocks(V1AnalyticsManageStocksRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.V1AnalyticsManageStocksResponse.class).execute("/v1/analytics/manage/stocks", request);
    }

    @Override
    public Analyticsv1AnalyticsDecommissionedGoodsResponse analyticsDecommissionedGoods(Analyticsv1AnalyticsDecommissionedGoodsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.Analyticsv1AnalyticsDecommissionedGoodsResponse.class).execute("/v1/analytics/decommissioned-goods", request);
    }

    @Override
    public Analyticsv1AnalyticsCategoryComparisonResponse analyticsCategoryComparison(Analyticsv1AnalyticsCategoryComparisonRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.Analyticsv1AnalyticsCategoryComparisonResponse.class).execute("/v1/analytics/category/comparison", request);
    }

    @Override
    public V1GetSupplyReturnsSummaryReportResponse getSupplyReturnsSummaryReport(V1GetSupplyReturnsSummaryReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.V1GetSupplyReturnsSummaryReportResponse.class).execute("/v1/removal/from-supply/list", request);
    }

    @Override
    public V1GetSupplierReturnsSummaryReportResponse getSupplierReturnsSummaryReport(V1GetSupplierReturnsSummaryReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.V1GetSupplierReturnsSummaryReportResponse.class).execute("/v1/removal/from-stock/list", request);
    }

    @Override
    public V1SetProductStairwayDiscountByQuantityResponse setProductStairwayDiscountByQuantity(V1SetProductStairwayDiscountByQuantityRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.V1SetProductStairwayDiscountByQuantityResponse.class).execute("/v1/product/stairway-discount/by-quantity/set", request);
    }

    @Override
    public V1GetProductStairwayDiscountByQuantityResponse getProductStairwayDiscountByQuantity(V1GetProductStairwayDiscountByQuantityRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.V1GetProductStairwayDiscountByQuantityResponse.class).execute("/v1/product/stairway-discount/by-quantity/get", request);
    }

    @Override
    public V1GetFinanceBalanceV1Response getFinanceBalanceV1(V1GetFinanceBalanceV1Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.V1GetFinanceBalanceV1Response.class).execute("/v1/finance/balance", request);
    }

    @Override
    public V2GetDiscountTaskListV2Response getDiscountTaskListV2(V2GetDiscountTaskListV2Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.V2GetDiscountTaskListV2Response.class).execute("/v2/actions/discounts-task/list", request);
    }

    @Override
    public Productv1ProductVisibilitySetResponse productVisibilitySet(Productv1ProductVisibilitySetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.Productv1ProductVisibilitySetResponse.class).execute("/v1/product/visibility/set", request);
    }

    @Override
    public Postingv2PostingDigitalListResponse postingDigitalList(Postingv2PostingDigitalListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.Postingv2PostingDigitalListResponse.class).execute("/v2/posting/digital/list", request);
    }

    @Override
    public Financev1GetFinanceAccrualPostingsResponse getFinanceAccrualPostings(Financev1GetFinanceAccrualPostingsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.Financev1GetFinanceAccrualPostingsResponse.class).execute("/v1/finance/accrual/postings", request);
    }

    @Override
    public Financev1GetFinanceAccrualTypesResponse getFinanceAccrualTypes() throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.Financev1GetFinanceAccrualTypesResponse.class).execute("/v1/finance/accrual/types", null);
    }

    @Override
    public Financev1GetFinanceAccrualByDayResponse getFinanceAccrualByDay(Financev1GetFinanceAccrualByDayRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.Financev1GetFinanceAccrualByDayResponse.class).execute("/v1/finance/accrual/by-day", request);
    }

    @Override
    public Productv1ProductVisibilityInfoResponse productVisibilityInfo(Productv1ProductVisibilityInfoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.Productv1ProductVisibilityInfoResponse.class).execute("/v1/product/visibility/info", request);
    }

    @Override
    public Postingv1GetFbpPostingResponse getFbpPosting(Postingv1GetFbpPostingRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.Postingv1GetFbpPostingResponse.class).execute("/v1/posting/fbp/get", request);
    }

    @Override
    public Categorydescriptionv1DescriptionCategoryDependentAttributesResponse descriptionCategoryDependentAttributes(Categorydescriptionv1DescriptionCategoryDependentAttributesRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.Categorydescriptionv1DescriptionCategoryDependentAttributesResponse.class).execute("/v1/description-category/dependent-attributes", request);
    }

    @Override
    public Categorydescriptionv1DescriptionCategoryDependentAttributesValuesResponse descriptionCategoryDependentAttributesValues(Categorydescriptionv1DescriptionCategoryDependentAttributesValuesRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.Categorydescriptionv1DescriptionCategoryDependentAttributesValuesResponse.class).execute("/v1/description-category/dependent-attributes/values", request);
    }

    @Override
    public Analyticsv1AnalyticsLocalSaleTotalResponse analyticsLocalSaleTotal(Analyticsv1AnalyticsLocalSaleTotalRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleTotalResponse.class).execute("/v1/analytics/local-sale/total", request);
    }

    @Override
    public Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponse analyticsLocalSaleClustersItemsInfo(Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponse.class).execute("/v1/analytics/local-sale/clusters-items/info", request);
    }

    @Override
    public Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponse analyticsLocalSaleItemsClustersInfo(Analyticsv1AnalyticsLocalSaleItemsClustersInfoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponse.class).execute("/v1/analytics/local-sale/items-clusters/info", request);
    }

    @Override
    public V1WarehouseRfbsReturnPointListResponse warehouseRfbsReturnPointList(V1WarehouseRfbsReturnPointListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.V1WarehouseRfbsReturnPointListResponse.class).execute("/v1/warehouse/rfbs/return-point/list", request);
    }

    @Override
    public Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponse supplyOrderShipmentPlanComplianceGet() throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponse.class).execute("/v1/supply-order/shipment-plan-compliance/get", null);
    }

    @Override
    public Returnv1BoxGetByBarcodeResponse boxGetByBarcode(Returnv1BoxGetByBarcodeRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.Returnv1BoxGetByBarcodeResponse.class).execute("/v1/return/box/get-by-barcode", request);
    }

    @Override
    public Productv1ProductMismatchesListResponse productMismatchesList(Productv1ProductMismatchesListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.Productv1ProductMismatchesListResponse.class).execute("/v1/product/mismatches/list", request);
    }

    @Override
    public Reportv1ReportFinanceRealizationListResponse reportFinanceRealizationList(Reportv1ReportFinanceRealizationListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.Reportv1ReportFinanceRealizationListResponse.class).execute("/v1/report/finance/realization/list", request);
    }

    @Override
    public Reportv1CreateFinanceRealizationNumberReportResponse createFinanceRealizationNumberReport(Reportv1CreateFinanceRealizationNumberReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.Reportv1CreateFinanceRealizationNumberReportResponse.class).execute("/v1/report/finance/realization/number/create", request);
    }

    @Override
    public Reportv1CreateFinanceRealizationNumberPostingReportResponse createFinanceRealizationNumberPostingReport(Reportv1CreateFinanceRealizationNumberPostingReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.betamethod.Reportv1CreateFinanceRealizationNumberPostingReportResponse.class).execute("/v1/report/finance/realization/number/posting/create", request);
    }

}
