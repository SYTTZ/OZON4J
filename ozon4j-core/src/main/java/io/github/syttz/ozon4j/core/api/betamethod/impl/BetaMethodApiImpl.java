package io.github.syttz.ozon4j.core.api.betamethod.impl;

import io.github.syttz.ozon4j.core.api.betamethod.BetaMethodApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsCategoryComparisonRequest;
import io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsCategoryComparisonResponse;
import io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsDecommissionedGoodsRequest;
import io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsDecommissionedGoodsResponse;
import io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequest;
import io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponse;
import io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleItemsClustersInfoRequest;
import io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponse;
import io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleTotalRequest;
import io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleTotalResponse;
import io.github.syttz.ozon4j.model.betamethod.Categorydescriptionv1DescriptionCategoryDependentAttributesRequest;
import io.github.syttz.ozon4j.model.betamethod.Categorydescriptionv1DescriptionCategoryDependentAttributesResponse;
import io.github.syttz.ozon4j.model.betamethod.Categorydescriptionv1DescriptionCategoryDependentAttributesValuesRequest;
import io.github.syttz.ozon4j.model.betamethod.Categorydescriptionv1DescriptionCategoryDependentAttributesValuesResponse;
import io.github.syttz.ozon4j.model.betamethod.Financev1GetFinanceAccrualByDayRequest;
import io.github.syttz.ozon4j.model.betamethod.Financev1GetFinanceAccrualByDayResponse;
import io.github.syttz.ozon4j.model.betamethod.Financev1GetFinanceAccrualPostingsRequest;
import io.github.syttz.ozon4j.model.betamethod.Financev1GetFinanceAccrualPostingsResponse;
import io.github.syttz.ozon4j.model.betamethod.Financev1GetFinanceAccrualTypesResponse;
import io.github.syttz.ozon4j.model.betamethod.Postingv1GetFbpPostingRequest;
import io.github.syttz.ozon4j.model.betamethod.Postingv1GetFbpPostingResponse;
import io.github.syttz.ozon4j.model.betamethod.Postingv2PostingDigitalListRequest;
import io.github.syttz.ozon4j.model.betamethod.Postingv2PostingDigitalListResponse;
import io.github.syttz.ozon4j.model.betamethod.Productv1ProductMismatchesListRequest;
import io.github.syttz.ozon4j.model.betamethod.Productv1ProductMismatchesListResponse;
import io.github.syttz.ozon4j.model.betamethod.Productv1ProductVisibilityInfoRequest;
import io.github.syttz.ozon4j.model.betamethod.Productv1ProductVisibilityInfoResponse;
import io.github.syttz.ozon4j.model.betamethod.Productv1ProductVisibilitySetRequest;
import io.github.syttz.ozon4j.model.betamethod.Productv1ProductVisibilitySetResponse;
import io.github.syttz.ozon4j.model.betamethod.Reportv1CreateFinanceRealizationNumberPostingReportRequest;
import io.github.syttz.ozon4j.model.betamethod.Reportv1CreateFinanceRealizationNumberPostingReportResponse;
import io.github.syttz.ozon4j.model.betamethod.Reportv1CreateFinanceRealizationNumberReportRequest;
import io.github.syttz.ozon4j.model.betamethod.Reportv1CreateFinanceRealizationNumberReportResponse;
import io.github.syttz.ozon4j.model.betamethod.Reportv1ReportFinanceRealizationListRequest;
import io.github.syttz.ozon4j.model.betamethod.Reportv1ReportFinanceRealizationListResponse;
import io.github.syttz.ozon4j.model.betamethod.Returnv1BoxGetByBarcodeRequest;
import io.github.syttz.ozon4j.model.betamethod.Returnv1BoxGetByBarcodeResponse;
import io.github.syttz.ozon4j.model.betamethod.Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponse;
import io.github.syttz.ozon4j.model.betamethod.V1AnalyticsManageStocksRequest;
import io.github.syttz.ozon4j.model.betamethod.V1AnalyticsManageStocksResponse;
import io.github.syttz.ozon4j.model.betamethod.V1GetFinanceBalanceV1Request;
import io.github.syttz.ozon4j.model.betamethod.V1GetFinanceBalanceV1Response;
import io.github.syttz.ozon4j.model.betamethod.V1GetProductStairwayDiscountByQuantityRequest;
import io.github.syttz.ozon4j.model.betamethod.V1GetProductStairwayDiscountByQuantityResponse;
import io.github.syttz.ozon4j.model.betamethod.V1GetSupplierReturnsSummaryReportRequest;
import io.github.syttz.ozon4j.model.betamethod.V1GetSupplierReturnsSummaryReportResponse;
import io.github.syttz.ozon4j.model.betamethod.V1GetSupplyReturnsSummaryReportRequest;
import io.github.syttz.ozon4j.model.betamethod.V1GetSupplyReturnsSummaryReportResponse;
import io.github.syttz.ozon4j.model.betamethod.V1SetProductStairwayDiscountByQuantityRequest;
import io.github.syttz.ozon4j.model.betamethod.V1SetProductStairwayDiscountByQuantityResponse;
import io.github.syttz.ozon4j.model.betamethod.V1WarehouseRfbsReturnPointListRequest;
import io.github.syttz.ozon4j.model.betamethod.V1WarehouseRfbsReturnPointListResponse;
import io.github.syttz.ozon4j.model.betamethod.V2GetDiscountTaskListV2Request;
import io.github.syttz.ozon4j.model.betamethod.V2GetDiscountTaskListV2Response;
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
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V1AnalyticsManageStocksResponse manageStocks(V1AnalyticsManageStocksRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.V1AnalyticsManageStocksResponse.class).execute("/v1/analytics/manage/stocks", request);
    }

    @Override
    public Analyticsv1AnalyticsDecommissionedGoodsResponse analyticsDecommissionedGoods(Analyticsv1AnalyticsDecommissionedGoodsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsDecommissionedGoodsResponse.class).execute("/v1/analytics/decommissioned-goods", request);
    }

    @Override
    public Analyticsv1AnalyticsCategoryComparisonResponse analyticsCategoryComparison(Analyticsv1AnalyticsCategoryComparisonRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsCategoryComparisonResponse.class).execute("/v1/analytics/category/comparison", request);
    }

    @Override
    public V1GetSupplyReturnsSummaryReportResponse getSupplyReturnsSummaryReport(V1GetSupplyReturnsSummaryReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.V1GetSupplyReturnsSummaryReportResponse.class).execute("/v1/removal/from-supply/list", request);
    }

    @Override
    public V1GetSupplierReturnsSummaryReportResponse getSupplierReturnsSummaryReport(V1GetSupplierReturnsSummaryReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.V1GetSupplierReturnsSummaryReportResponse.class).execute("/v1/removal/from-stock/list", request);
    }

    @Override
    public V1SetProductStairwayDiscountByQuantityResponse setProductStairwayDiscountByQuantity(V1SetProductStairwayDiscountByQuantityRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.V1SetProductStairwayDiscountByQuantityResponse.class).execute("/v1/product/stairway-discount/by-quantity/set", request);
    }

    @Override
    public V1GetProductStairwayDiscountByQuantityResponse getProductStairwayDiscountByQuantity(V1GetProductStairwayDiscountByQuantityRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.V1GetProductStairwayDiscountByQuantityResponse.class).execute("/v1/product/stairway-discount/by-quantity/get", request);
    }

    @Override
    public V1GetFinanceBalanceV1Response getFinanceBalanceV1(V1GetFinanceBalanceV1Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.V1GetFinanceBalanceV1Response.class).execute("/v1/finance/balance", request);
    }

    @Override
    public V2GetDiscountTaskListV2Response getDiscountTaskListV2(V2GetDiscountTaskListV2Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.V2GetDiscountTaskListV2Response.class).execute("/v2/actions/discounts-task/list", request);
    }

    @Override
    public Productv1ProductVisibilitySetResponse productVisibilitySet(Productv1ProductVisibilitySetRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.Productv1ProductVisibilitySetResponse.class).execute("/v1/product/visibility/set", request);
    }

    @Override
    public Postingv2PostingDigitalListResponse postingDigitalList(Postingv2PostingDigitalListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.Postingv2PostingDigitalListResponse.class).execute("/v2/posting/digital/list", request);
    }

    @Override
    public Financev1GetFinanceAccrualPostingsResponse getFinanceAccrualPostings(Financev1GetFinanceAccrualPostingsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.Financev1GetFinanceAccrualPostingsResponse.class).execute("/v1/finance/accrual/postings", request);
    }

    @Override
    public Financev1GetFinanceAccrualTypesResponse getFinanceAccrualTypes() throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.Financev1GetFinanceAccrualTypesResponse.class).execute("/v1/finance/accrual/types", null);
    }

    @Override
    public Financev1GetFinanceAccrualByDayResponse getFinanceAccrualByDay(Financev1GetFinanceAccrualByDayRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.Financev1GetFinanceAccrualByDayResponse.class).execute("/v1/finance/accrual/by-day", request);
    }

    @Override
    public Productv1ProductVisibilityInfoResponse productVisibilityInfo(Productv1ProductVisibilityInfoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.Productv1ProductVisibilityInfoResponse.class).execute("/v1/product/visibility/info", request);
    }

    @Override
    public Postingv1GetFbpPostingResponse getFbpPosting(Postingv1GetFbpPostingRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.Postingv1GetFbpPostingResponse.class).execute("/v1/posting/fbp/get", request);
    }

    @Override
    public Categorydescriptionv1DescriptionCategoryDependentAttributesResponse descriptionCategoryDependentAttributes(Categorydescriptionv1DescriptionCategoryDependentAttributesRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.Categorydescriptionv1DescriptionCategoryDependentAttributesResponse.class).execute("/v1/description-category/dependent-attributes", request);
    }

    @Override
    public Categorydescriptionv1DescriptionCategoryDependentAttributesValuesResponse descriptionCategoryDependentAttributesValues(Categorydescriptionv1DescriptionCategoryDependentAttributesValuesRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.Categorydescriptionv1DescriptionCategoryDependentAttributesValuesResponse.class).execute("/v1/description-category/dependent-attributes/values", request);
    }

    @Override
    public Analyticsv1AnalyticsLocalSaleTotalResponse analyticsLocalSaleTotal(Analyticsv1AnalyticsLocalSaleTotalRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleTotalResponse.class).execute("/v1/analytics/local-sale/total", request);
    }

    @Override
    public Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponse analyticsLocalSaleClustersItemsInfo(Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponse.class).execute("/v1/analytics/local-sale/clusters-items/info", request);
    }

    @Override
    public Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponse analyticsLocalSaleItemsClustersInfo(Analyticsv1AnalyticsLocalSaleItemsClustersInfoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponse.class).execute("/v1/analytics/local-sale/items-clusters/info", request);
    }

    @Override
    public V1WarehouseRfbsReturnPointListResponse warehouseRfbsReturnPointList(V1WarehouseRfbsReturnPointListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.V1WarehouseRfbsReturnPointListResponse.class).execute("/v1/warehouse/rfbs/return-point/list", request);
    }

    @Override
    public Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponse supplyOrderShipmentPlanComplianceGet() throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponse.class).execute("/v1/supply-order/shipment-plan-compliance/get", null);
    }

    @Override
    public Returnv1BoxGetByBarcodeResponse boxGetByBarcode(Returnv1BoxGetByBarcodeRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.Returnv1BoxGetByBarcodeResponse.class).execute("/v1/return/box/get-by-barcode", request);
    }

    @Override
    public Productv1ProductMismatchesListResponse productMismatchesList(Productv1ProductMismatchesListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.Productv1ProductMismatchesListResponse.class).execute("/v1/product/mismatches/list", request);
    }

    @Override
    public Reportv1ReportFinanceRealizationListResponse reportFinanceRealizationList(Reportv1ReportFinanceRealizationListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.Reportv1ReportFinanceRealizationListResponse.class).execute("/v1/report/finance/realization/list", request);
    }

    @Override
    public Reportv1CreateFinanceRealizationNumberReportResponse createFinanceRealizationNumberReport(Reportv1CreateFinanceRealizationNumberReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.Reportv1CreateFinanceRealizationNumberReportResponse.class).execute("/v1/report/finance/realization/number/create", request);
    }

    @Override
    public Reportv1CreateFinanceRealizationNumberPostingReportResponse createFinanceRealizationNumberPostingReport(Reportv1CreateFinanceRealizationNumberPostingReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.betamethod.Reportv1CreateFinanceRealizationNumberPostingReportResponse.class).execute("/v1/report/finance/realization/number/posting/create", request);
    }

}
