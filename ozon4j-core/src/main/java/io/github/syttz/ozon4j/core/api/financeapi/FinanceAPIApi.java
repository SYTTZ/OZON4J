package io.github.syttz.ozon4j.core.api.financeapi;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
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
 * FinanceAPI 相关接口（由 paths 生成）
 *
 * 共 10 个同步方法，失败抛 OzonErrorException。
 */
public interface FinanceAPIApi {

    /**
     * Отчёт о реализации товаров (версия 2)
     *
     * POST /v2/finance/realization
     */
    V2GetRealizationReportResponseV2 getRealizationReportV2(V2GetRealizationReportRequestV2 request) throws OzonErrorException, IOException;

    /**
     * Позаказный отчёт о реализации товаров
     *
     * POST /v1/finance/realization/posting
     */
    V1GetRealizationReportPostingResponse getRealizationReportV1(V1GetRealizationReportPostingRequest request) throws OzonErrorException, IOException;

    /**
     * Список транзакций
     *
     * POST /v3/finance/transaction/list
     */
    Financev3FinanceTransactionListV3Response financeTransactionListV3(Financev3FinanceTransactionListV3Request request) throws OzonErrorException, IOException;

    /**
     * Суммы транзакций
     *
     * POST /v3/finance/transaction/totals
     */
    Financev3FinanceTransactionTotalsV3Response financeTransactionTotalV3(Financev3FinanceTransactionTotalsV3Request request) throws OzonErrorException, IOException;

    /**
     * Реестр продаж юридическим лицам
     *
     * POST /v1/finance/document-b2b-sales
     */
    CommonCreateReportResponse createDocumentB2BSalesReport(V1CreateDocumentB2BSalesReportRequest request) throws OzonErrorException, IOException;

    /**
     * Реестр продаж юридическим лицам в JSON-формате
     *
     * POST /v1/finance/document-b2b-sales/json
     */
    V1CreateDocumentB2BSalesJSONReportResponse createDocumentB2BSalesJSONReport(V1CreateDocumentB2BSalesJSONReportRequest request) throws OzonErrorException, IOException;

    /**
     * Отчёт о взаиморасчётах
     *
     * POST /v1/finance/mutual-settlement
     */
    CommonCreateReportResponse createMutualSettlementReport(V1CreateMutualSettlementReportRequest request) throws OzonErrorException, IOException;

    /**
     * Отчёт о выкупленных товарах
     *
     * POST /v1/finance/products/buyout
     */
    V1GetFinanceProductsBuyoutResponse getFinanceProductsBuyout(V1GetFinanceProductsBuyoutRequest request) throws OzonErrorException, IOException;

    /**
     * Отчёт о компенсациях
     *
     * POST /v1/finance/compensation
     */
    CreateReportResponse getCompensationReport(V1GetCompensationReportRequest request) throws OzonErrorException, IOException;

    /**
     * Отчёт о декомпенсациях
     *
     * POST /v1/finance/decompensation
     */
    CreateReportResponse getDecompensationReport(V1GetDecompensationReportRequest request) throws OzonErrorException, IOException;

}
