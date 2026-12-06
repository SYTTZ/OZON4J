package io.github.syttz.ozon4j.core.api.reportapi;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.reportapi.CommonCreateReportResponse;
import io.github.syttz.ozon4j.model.reportapi.ReportCreateCompanyPostingsReportRequest;
import io.github.syttz.ozon4j.model.reportapi.ReportCreateCompanyProductsReportRequest;
import io.github.syttz.ozon4j.model.reportapi.ReportCreateDiscountedRequest;
import io.github.syttz.ozon4j.model.reportapi.ReportCreateDiscountedResponse;
import io.github.syttz.ozon4j.model.reportapi.ReportCreateReportResponse;
import io.github.syttz.ozon4j.model.reportapi.ReportReportInfoRequest;
import io.github.syttz.ozon4j.model.reportapi.ReportReportInfoResponse;
import io.github.syttz.ozon4j.model.reportapi.ReportReportListRequest;
import io.github.syttz.ozon4j.model.reportapi.ReportReportListResponse;
import io.github.syttz.ozon4j.model.reportapi.Reportv1CreateCompanyFinanceRealizationPostingReportRequest;
import io.github.syttz.ozon4j.model.reportapi.Reportv1CreateCompanyFinanceRealizationPostingReportResponse;
import io.github.syttz.ozon4j.model.reportapi.V1CreatePlacementByProductsReportRequest;
import io.github.syttz.ozon4j.model.reportapi.V1CreatePlacementByProductsReportResponse;
import io.github.syttz.ozon4j.model.reportapi.V1CreatePlacementBySuppliesReportRequest;
import io.github.syttz.ozon4j.model.reportapi.V1CreatePlacementBySuppliesReportResponse;
import io.github.syttz.ozon4j.model.reportapi.V1CreateStockByWarehouseReportRequest;
import io.github.syttz.ozon4j.model.reportapi.V1ReportMarkedProductsSalesCreateRequest;
import io.github.syttz.ozon4j.model.reportapi.V2ReportReturnsCreateRequest;
import io.github.syttz.ozon4j.model.reportapi.V2ReportReturnsCreateResponse;
import io.github.syttz.ozon4j.model.reportapi.V3FinanceCashFlowStatementListRequest;
import io.github.syttz.ozon4j.model.reportapi.V3FinanceCashFlowStatementListResponse;
import java.io.IOException;

/**
 * ReportAPI 相关接口（由 paths 生成）
 *
 * 共 12 个同步方法，失败抛 OzonErrorException。
 */
public interface ReportAPIApi {

    /**
     * Информация об отчёте
     *
     * POST /v1/report/info
     */
    ReportReportInfoResponse reportInfo(ReportReportInfoRequest request) throws OzonErrorException, IOException;

    /**
     * Список отчётов
     *
     * POST /v1/report/list
     */
    ReportReportListResponse reportList(ReportReportListRequest request) throws OzonErrorException, IOException;

    /**
     * Отчёт по товарам
     *
     * POST /v1/report/products/create
     */
    ReportCreateReportResponse createCompanyProductsReport(ReportCreateCompanyProductsReportRequest request) throws OzonErrorException, IOException;

    /**
     * Отчёт о возвратах
     *
     * POST /v2/report/returns/create
     */
    V2ReportReturnsCreateResponse reportReturnsCreate(V2ReportReturnsCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Отчёт об отправлениях
     *
     * POST /v1/report/postings/create
     */
    ReportCreateReportResponse createCompanyPostingsReport(ReportCreateCompanyPostingsReportRequest request) throws OzonErrorException, IOException;

    /**
     * Финансовый отчёт
     *
     * POST /v1/finance/cash-flow-statement/list
     */
    V3FinanceCashFlowStatementListResponse financeCashFlowStatementList(V3FinanceCashFlowStatementListRequest request) throws OzonErrorException, IOException;

    /**
     * Отчёт об уценённых товарах
     *
     * POST /v1/report/discounted/create
     */
    ReportCreateDiscountedResponse createDiscountedReport(ReportCreateDiscountedRequest request) throws OzonErrorException, IOException;

    /**
     * Отчёт об остатках на FBS-складе
     *
     * POST /v1/report/warehouse/stock
     */
    CommonCreateReportResponse createStockByWarehouseReport(V1CreateStockByWarehouseReportRequest request) throws OzonErrorException, IOException;

    /**
     * Получить отчёт о стоимости размещения по товарам
     *
     * POST /v1/report/placement/by-products/create
     */
    V1CreatePlacementByProductsReportResponse createPlacementByProductsReport(V1CreatePlacementByProductsReportRequest request) throws OzonErrorException, IOException;

    /**
     * Получить отчёт о стоимости размещения по поставкам
     *
     * POST /v1/report/placement/by-supplies/create
     */
    V1CreatePlacementBySuppliesReportResponse createPlacementBySuppliesReport(V1CreatePlacementBySuppliesReportRequest request) throws OzonErrorException, IOException;

    /**
     * Сгенерировать отчёт по продажам товаров с маркировкой
     *
     * POST /v1/report/marked-products-sales/create
     */
    CommonCreateReportResponse createCompanyMarkedProductsSalesReport(V1ReportMarkedProductsSalesCreateRequest request) throws OzonErrorException, IOException;

    /**
     * Получить позаказный отчёт о реализации товаров
     *
     * POST /v1/report/realization/posting/create
     */
    Reportv1CreateCompanyFinanceRealizationPostingReportResponse createCompanyFinanceRealizationPostingReport(Reportv1CreateCompanyFinanceRealizationPostingReportRequest request) throws OzonErrorException, IOException;

}
