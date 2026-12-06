package io.github.syttz.ozon4j.core.api.financeapi.impl;

import io.github.syttz.ozon4j.core.api.financeapi.FinanceAPIApi;
import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.financeapi.CreateReportResponse;
import io.github.syttz.ozon4j.model.financeapi.Financev3FinanceTransactionListV3Request;
import io.github.syttz.ozon4j.model.financeapi.Financev3FinanceTransactionListV3Response;
import io.github.syttz.ozon4j.model.financeapi.Financev3FinanceTransactionTotalsV3Request;
import io.github.syttz.ozon4j.model.financeapi.Financev3FinanceTransactionTotalsV3Response;
import io.github.syttz.ozon4j.model.financeapi.V1CreateDocumentB2BSalesJSONReportRequest;
import io.github.syttz.ozon4j.model.financeapi.V1CreateDocumentB2BSalesJSONReportResponse;
import io.github.syttz.ozon4j.model.financeapi.V1CreateDocumentB2BSalesReportRequest;
import io.github.syttz.ozon4j.model.financeapi.V1CreateMutualSettlementReportRequest;
import io.github.syttz.ozon4j.model.financeapi.V1GetCompensationReportRequest;
import io.github.syttz.ozon4j.model.financeapi.V1GetDecompensationReportRequest;
import io.github.syttz.ozon4j.model.financeapi.V1GetFinanceProductsBuyoutRequest;
import io.github.syttz.ozon4j.model.financeapi.V1GetFinanceProductsBuyoutResponse;
import io.github.syttz.ozon4j.model.financeapi.V1GetRealizationReportPostingRequest;
import io.github.syttz.ozon4j.model.financeapi.V1GetRealizationReportPostingResponse;
import io.github.syttz.ozon4j.model.financeapi.V2GetRealizationReportRequestV2;
import io.github.syttz.ozon4j.model.financeapi.V2GetRealizationReportResponseV2;
import io.github.syttz.ozon4j.model.reportapi.CommonCreateReportResponse;
import java.io.IOException;

/**
 * FinanceAPIApi 的默认实现（OkHttp 异步）
 */
public class FinanceAPIApiImpl implements FinanceAPIApi {

    private final OzonHttpClient httpClient;

    public FinanceAPIApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态），对应 WxJava 的 RequestExecutor.create(requestHttp)。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public V2GetRealizationReportResponseV2 getRealizationReportV2(V2GetRealizationReportRequestV2 request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.financeapi.V2GetRealizationReportResponseV2.class).execute("/v2/finance/realization", request);
    }

    @Override
    public V1GetRealizationReportPostingResponse getRealizationReportV1(V1GetRealizationReportPostingRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.financeapi.V1GetRealizationReportPostingResponse.class).execute("/v1/finance/realization/posting", request);
    }

    @Override
    public Financev3FinanceTransactionListV3Response financeTransactionListV3(Financev3FinanceTransactionListV3Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.financeapi.Financev3FinanceTransactionListV3Response.class).execute("/v3/finance/transaction/list", request);
    }

    @Override
    public Financev3FinanceTransactionTotalsV3Response financeTransactionTotalV3(Financev3FinanceTransactionTotalsV3Request request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.financeapi.Financev3FinanceTransactionTotalsV3Response.class).execute("/v3/finance/transaction/totals", request);
    }

    @Override
    public CommonCreateReportResponse createDocumentB2BSalesReport(V1CreateDocumentB2BSalesReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reportapi.CommonCreateReportResponse.class).execute("/v1/finance/document-b2b-sales", request);
    }

    @Override
    public V1CreateDocumentB2BSalesJSONReportResponse createDocumentB2BSalesJSONReport(V1CreateDocumentB2BSalesJSONReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.financeapi.V1CreateDocumentB2BSalesJSONReportResponse.class).execute("/v1/finance/document-b2b-sales/json", request);
    }

    @Override
    public CommonCreateReportResponse createMutualSettlementReport(V1CreateMutualSettlementReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.reportapi.CommonCreateReportResponse.class).execute("/v1/finance/mutual-settlement", request);
    }

    @Override
    public V1GetFinanceProductsBuyoutResponse getFinanceProductsBuyout(V1GetFinanceProductsBuyoutRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.financeapi.V1GetFinanceProductsBuyoutResponse.class).execute("/v1/finance/products/buyout", request);
    }

    @Override
    public CreateReportResponse getCompensationReport(V1GetCompensationReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.financeapi.CreateReportResponse.class).execute("/v1/finance/compensation", request);
    }

    @Override
    public CreateReportResponse getDecompensationReport(V1GetDecompensationReportRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.financeapi.CreateReportResponse.class).execute("/v1/finance/decompensation", request);
    }

}
