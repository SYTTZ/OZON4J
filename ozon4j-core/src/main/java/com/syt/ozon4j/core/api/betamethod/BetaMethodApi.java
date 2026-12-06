package com.syt.ozon4j.core.api.betamethod;

import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.http.OzonHttpClients;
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
 * BetaMethod 相关接口（由 paths 生成）
 *
 * 共 28 个同步方法，失败抛 OzonErrorException。
 */
public interface BetaMethodApi {

    /**
     * Управление остатками
     *
     * POST /v1/analytics/manage/stocks
     */
    V1AnalyticsManageStocksResponse manageStocks(V1AnalyticsManageStocksRequest request) throws OzonErrorException, IOException;

    /**
     * Получить отчёт о списанных товарах
     *
     * POST /v1/analytics/decommissioned-goods
     */
    Analyticsv1AnalyticsDecommissionedGoodsResponse analyticsDecommissionedGoods(Analyticsv1AnalyticsDecommissionedGoodsRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о сравнении категорий
     *
     * POST /v1/analytics/category/comparison
     */
    Analyticsv1AnalyticsCategoryComparisonResponse analyticsCategoryComparison(Analyticsv1AnalyticsCategoryComparisonRequest request) throws OzonErrorException, IOException;

    /**
     * Отчёт по вывозу и утилизации с поставки FBO
     *
     * POST /v1/removal/from-supply/list
     */
    V1GetSupplyReturnsSummaryReportResponse getSupplyReturnsSummaryReport(V1GetSupplyReturnsSummaryReportRequest request) throws OzonErrorException, IOException;

    /**
     * Отчёт по вывозу и утилизации со стока FBO
     *
     * POST /v1/removal/from-stock/list
     */
    V1GetSupplierReturnsSummaryReportResponse getSupplierReturnsSummaryReport(V1GetSupplierReturnsSummaryReportRequest request) throws OzonErrorException, IOException;

    /**
     * Управлять скидкой от количества
     *
     * POST /v1/product/stairway-discount/by-quantity/set
     */
    V1SetProductStairwayDiscountByQuantityResponse setProductStairwayDiscountByQuantity(V1SetProductStairwayDiscountByQuantityRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о скидке от количества
     *
     * POST /v1/product/stairway-discount/by-quantity/get
     */
    V1GetProductStairwayDiscountByQuantityResponse getProductStairwayDiscountByQuantity(V1GetProductStairwayDiscountByQuantityRequest request) throws OzonErrorException, IOException;

    /**
     * Получить отчёт о балансе
     *
     * POST /v1/finance/balance
     */
    V1GetFinanceBalanceV1Response getFinanceBalanceV1(V1GetFinanceBalanceV1Request request) throws OzonErrorException, IOException;

    /**
     * Получить список заявок на скидку
     *
     * POST /v2/actions/discounts-task/list
     */
    V2GetDiscountTaskListV2Response getDiscountTaskListV2(V2GetDiscountTaskListV2Request request) throws OzonErrorException, IOException;

    /**
     * Настроить видимость товара на витрине Ozon и Ozon Селект
     *
     * POST /v1/product/visibility/set
     */
    Productv1ProductVisibilitySetResponse productVisibilitySet(Productv1ProductVisibilitySetRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список отправлений
     *
     * POST /v2/posting/digital/list
     */
    Postingv2PostingDigitalListResponse postingDigitalList(Postingv2PostingDigitalListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить начисления по отправлениям
     *
     * POST /v1/finance/accrual/postings
     */
    Financev1GetFinanceAccrualPostingsResponse getFinanceAccrualPostings(Financev1GetFinanceAccrualPostingsRequest request) throws OzonErrorException, IOException;

    /**
     * Получить справочник начислений
     *
     * POST /v1/finance/accrual/types
     */
    Financev1GetFinanceAccrualTypesResponse getFinanceAccrualTypes() throws OzonErrorException, IOException;

    /**
     * Получить начисления за день
     *
     * POST /v1/finance/accrual/by-day
     */
    Financev1GetFinanceAccrualByDayResponse getFinanceAccrualByDay(Financev1GetFinanceAccrualByDayRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о видимости товара
     *
     * POST /v1/product/visibility/info
     */
    Productv1ProductVisibilityInfoResponse productVisibilityInfo(Productv1ProductVisibilityInfoRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию об отправлении по идентификатору
     *
     * POST /v1/posting/fbp/get
     */
    Postingv1GetFbpPostingResponse getFbpPosting(Postingv1GetFbpPostingRequest request) throws OzonErrorException, IOException;

    /**
     * Получить зависимые характеристики
     *
     * POST /v1/description-category/dependent-attributes
     */
    Categorydescriptionv1DescriptionCategoryDependentAttributesResponse descriptionCategoryDependentAttributes(Categorydescriptionv1DescriptionCategoryDependentAttributesRequest request) throws OzonErrorException, IOException;

    /**
     * Получить возможные значения дочерней характеристики
     *
     * POST /v1/description-category/dependent-attributes/values
     */
    Categorydescriptionv1DescriptionCategoryDependentAttributesValuesResponse descriptionCategoryDependentAttributesValues(Categorydescriptionv1DescriptionCategoryDependentAttributesValuesRequest request) throws OzonErrorException, IOException;

    /**
     * Получить общую информацию о локальности продаж
     *
     * POST /v1/analytics/local-sale/total
     */
    Analyticsv1AnalyticsLocalSaleTotalResponse analyticsLocalSaleTotal(Analyticsv1AnalyticsLocalSaleTotalRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о локальности продаж по кластерам
     *
     * POST /v1/analytics/local-sale/clusters-items/info
     */
    Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponse analyticsLocalSaleClustersItemsInfo(Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о локальности продаж товара по кластерам
     *
     * POST /v1/analytics/local-sale/items-clusters/info
     */
    Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponse analyticsLocalSaleItemsClustersInfo(Analyticsv1AnalyticsLocalSaleItemsClustersInfoRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список пунктов возврата для склада rFBS
     *
     * POST /v1/warehouse/rfbs/return-point/list
     */
    V1WarehouseRfbsReturnPointListResponse warehouseRfbsReturnPointList(V1WarehouseRfbsReturnPointListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить информацию о выполнении плана отгрузок
     *
     * POST /v1/supply-order/shipment-plan-compliance/get
     */
    Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponse supplyOrderShipmentPlanComplianceGet() throws OzonErrorException, IOException;

    /**
     * Получить информацию о возвратных коробках по штрихкоду с этикетки
     *
     * POST /v1/return/box/get-by-barcode
     */
    Returnv1BoxGetByBarcodeResponse boxGetByBarcode(Returnv1BoxGetByBarcodeRequest request) throws OzonErrorException, IOException;

    /**
     * Получить несоответствия характеристик товаров
     *
     * POST /v1/product/mismatches/list
     */
    Productv1ProductMismatchesListResponse productMismatchesList(Productv1ProductMismatchesListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список номеров отчётов о реализации товаров
     *
     * POST /v1/report/finance/realization/list
     */
    Reportv1ReportFinanceRealizationListResponse reportFinanceRealizationList(Reportv1ReportFinanceRealizationListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить идентификатор отчёта о реализации товаров по номеру
     *
     * POST /v1/report/finance/realization/number/create
     */
    Reportv1CreateFinanceRealizationNumberReportResponse createFinanceRealizationNumberReport(Reportv1CreateFinanceRealizationNumberReportRequest request) throws OzonErrorException, IOException;

    /**
     * Получить идентификатор позаказного отчёта о реализации товаров по номеру
     *
     * POST /v1/report/finance/realization/number/posting/create
     */
    Reportv1CreateFinanceRealizationNumberPostingReportResponse createFinanceRealizationNumberPostingReport(Reportv1CreateFinanceRealizationNumberPostingReportRequest request) throws OzonErrorException, IOException;

}
