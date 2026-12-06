package io.github.syttz.ozon4j.core.api.betamethod;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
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
