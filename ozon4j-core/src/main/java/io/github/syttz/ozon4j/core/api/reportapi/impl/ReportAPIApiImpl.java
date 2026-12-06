package io.github.syttz.ozon4j.core.api.reportapi.impl;

import io.github.syttz.ozon4j.core.api.reportapi.ReportAPIApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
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
 * ReportAPIApi 的默认实现（OkHttp 异步）
 */
public class ReportAPIApiImpl implements ReportAPIApi {

    private final OzonHttpClient httpClient;

    public ReportAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public ReportReportInfoResponse reportInfo(ReportReportInfoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reportapi.ReportReportInfoResponse.class).execute("/v1/report/info", request);
    }

    @Override
    public ReportReportListResponse reportList(ReportReportListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reportapi.ReportReportListResponse.class).execute("/v1/report/list", request);
    }

    @Override
    public ReportCreateReportResponse createCompanyProductsReport(ReportCreateCompanyProductsReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reportapi.ReportCreateReportResponse.class).execute("/v1/report/products/create", request);
    }

    @Override
    public V2ReportReturnsCreateResponse reportReturnsCreate(V2ReportReturnsCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reportapi.V2ReportReturnsCreateResponse.class).execute("/v2/report/returns/create", request);
    }

    @Override
    public ReportCreateReportResponse createCompanyPostingsReport(ReportCreateCompanyPostingsReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reportapi.ReportCreateReportResponse.class).execute("/v1/report/postings/create", request);
    }

    @Override
    public V3FinanceCashFlowStatementListResponse financeCashFlowStatementList(V3FinanceCashFlowStatementListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reportapi.V3FinanceCashFlowStatementListResponse.class).execute("/v1/finance/cash-flow-statement/list", request);
    }

    @Override
    public ReportCreateDiscountedResponse createDiscountedReport(ReportCreateDiscountedRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reportapi.ReportCreateDiscountedResponse.class).execute("/v1/report/discounted/create", request);
    }

    @Override
    public CommonCreateReportResponse createStockByWarehouseReport(V1CreateStockByWarehouseReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reportapi.CommonCreateReportResponse.class).execute("/v1/report/warehouse/stock", request);
    }

    @Override
    public V1CreatePlacementByProductsReportResponse createPlacementByProductsReport(V1CreatePlacementByProductsReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reportapi.V1CreatePlacementByProductsReportResponse.class).execute("/v1/report/placement/by-products/create", request);
    }

    @Override
    public V1CreatePlacementBySuppliesReportResponse createPlacementBySuppliesReport(V1CreatePlacementBySuppliesReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reportapi.V1CreatePlacementBySuppliesReportResponse.class).execute("/v1/report/placement/by-supplies/create", request);
    }

    @Override
    public CommonCreateReportResponse createCompanyMarkedProductsSalesReport(V1ReportMarkedProductsSalesCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reportapi.CommonCreateReportResponse.class).execute("/v1/report/marked-products-sales/create", request);
    }

    @Override
    public Reportv1CreateCompanyFinanceRealizationPostingReportResponse createCompanyFinanceRealizationPostingReport(Reportv1CreateCompanyFinanceRealizationPostingReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reportapi.Reportv1CreateCompanyFinanceRealizationPostingReportResponse.class).execute("/v1/report/realization/posting/create", request);
    }

}
