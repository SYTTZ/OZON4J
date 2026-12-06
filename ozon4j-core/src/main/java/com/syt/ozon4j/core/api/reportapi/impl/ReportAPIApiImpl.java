package com.syt.ozon4j.core.api.reportapi.impl;

import com.syt.ozon4j.core.api.reportapi.ReportAPIApi;
import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.impl.OzonClientImplSupport;
import com.syt.ozon4j.model.reportapi.CommonCreateReportResponse;
import com.syt.ozon4j.model.reportapi.ReportCreateCompanyPostingsReportRequest;
import com.syt.ozon4j.model.reportapi.ReportCreateCompanyProductsReportRequest;
import com.syt.ozon4j.model.reportapi.ReportCreateDiscountedRequest;
import com.syt.ozon4j.model.reportapi.ReportCreateDiscountedResponse;
import com.syt.ozon4j.model.reportapi.ReportCreateReportResponse;
import com.syt.ozon4j.model.reportapi.ReportReportInfoRequest;
import com.syt.ozon4j.model.reportapi.ReportReportInfoResponse;
import com.syt.ozon4j.model.reportapi.ReportReportListRequest;
import com.syt.ozon4j.model.reportapi.ReportReportListResponse;
import com.syt.ozon4j.model.reportapi.Reportv1CreateCompanyFinanceRealizationPostingReportRequest;
import com.syt.ozon4j.model.reportapi.Reportv1CreateCompanyFinanceRealizationPostingReportResponse;
import com.syt.ozon4j.model.reportapi.V1CreatePlacementByProductsReportRequest;
import com.syt.ozon4j.model.reportapi.V1CreatePlacementByProductsReportResponse;
import com.syt.ozon4j.model.reportapi.V1CreatePlacementBySuppliesReportRequest;
import com.syt.ozon4j.model.reportapi.V1CreatePlacementBySuppliesReportResponse;
import com.syt.ozon4j.model.reportapi.V1CreateStockByWarehouseReportRequest;
import com.syt.ozon4j.model.reportapi.V1ReportMarkedProductsSalesCreateRequest;
import com.syt.ozon4j.model.reportapi.V2ReportReturnsCreateRequest;
import com.syt.ozon4j.model.reportapi.V2ReportReturnsCreateResponse;
import com.syt.ozon4j.model.reportapi.V3FinanceCashFlowStatementListRequest;
import com.syt.ozon4j.model.reportapi.V3FinanceCashFlowStatementListResponse;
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
    private <T> com.syt.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public ReportReportInfoResponse reportInfo(ReportReportInfoRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.reportapi.ReportReportInfoResponse.class).execute("/v1/report/info", request);
    }

    @Override
    public ReportReportListResponse reportList(ReportReportListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.reportapi.ReportReportListResponse.class).execute("/v1/report/list", request);
    }

    @Override
    public ReportCreateReportResponse createCompanyProductsReport(ReportCreateCompanyProductsReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.reportapi.ReportCreateReportResponse.class).execute("/v1/report/products/create", request);
    }

    @Override
    public V2ReportReturnsCreateResponse reportReturnsCreate(V2ReportReturnsCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.reportapi.V2ReportReturnsCreateResponse.class).execute("/v2/report/returns/create", request);
    }

    @Override
    public ReportCreateReportResponse createCompanyPostingsReport(ReportCreateCompanyPostingsReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.reportapi.ReportCreateReportResponse.class).execute("/v1/report/postings/create", request);
    }

    @Override
    public V3FinanceCashFlowStatementListResponse financeCashFlowStatementList(V3FinanceCashFlowStatementListRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.reportapi.V3FinanceCashFlowStatementListResponse.class).execute("/v1/finance/cash-flow-statement/list", request);
    }

    @Override
    public ReportCreateDiscountedResponse createDiscountedReport(ReportCreateDiscountedRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.reportapi.ReportCreateDiscountedResponse.class).execute("/v1/report/discounted/create", request);
    }

    @Override
    public CommonCreateReportResponse createStockByWarehouseReport(V1CreateStockByWarehouseReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.reportapi.CommonCreateReportResponse.class).execute("/v1/report/warehouse/stock", request);
    }

    @Override
    public V1CreatePlacementByProductsReportResponse createPlacementByProductsReport(V1CreatePlacementByProductsReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.reportapi.V1CreatePlacementByProductsReportResponse.class).execute("/v1/report/placement/by-products/create", request);
    }

    @Override
    public V1CreatePlacementBySuppliesReportResponse createPlacementBySuppliesReport(V1CreatePlacementBySuppliesReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.reportapi.V1CreatePlacementBySuppliesReportResponse.class).execute("/v1/report/placement/by-supplies/create", request);
    }

    @Override
    public CommonCreateReportResponse createCompanyMarkedProductsSalesReport(V1ReportMarkedProductsSalesCreateRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.reportapi.CommonCreateReportResponse.class).execute("/v1/report/marked-products-sales/create", request);
    }

    @Override
    public Reportv1CreateCompanyFinanceRealizationPostingReportResponse createCompanyFinanceRealizationPostingReport(Reportv1CreateCompanyFinanceRealizationPostingReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(com.syt.ozon4j.model.reportapi.Reportv1CreateCompanyFinanceRealizationPostingReportResponse.class).execute("/v1/report/realization/posting/create", request);
    }

}
