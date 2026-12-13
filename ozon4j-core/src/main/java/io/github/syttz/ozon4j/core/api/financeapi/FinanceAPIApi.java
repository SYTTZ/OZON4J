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
     * 销售商品的报表 (2版本)
     *
     * POST /v2/finance/realization
     */
    V2GetRealizationReportResponseV2 getRealizationReportV2(V2GetRealizationReportRequestV2 request) throws OzonErrorException, IOException;

    /**
     * 销售商品的订单后报表
     *
     * POST /v1/finance/realization/posting
     */
    V1GetRealizationReportPostingResponse getRealizationReportV1(V1GetRealizationReportPostingRequest request) throws OzonErrorException, IOException;

    /**
     * 交易列表
     *
     * POST /v3/finance/transaction/list
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：官方已下线，无同路径替代。
     *
     * @deprecated 官方已下线，无同路径替代，该接口在服务端已返回 404，请改用替代版本。
     */
    Financev3FinanceTransactionListV3Response financeTransactionListV3(Financev3FinanceTransactionListV3Request request) throws OzonErrorException, IOException;

    /**
     * 交易的总额
     *
     * POST /v3/finance/transaction/totals
     *
     * **该接口已在服务端下线**（HTTP 404 page not found）：官方已下线，无同路径替代。
     *
     * @deprecated 官方已下线，无同路径替代，该接口在服务端已返回 404，请改用替代版本。
     */
    Financev3FinanceTransactionTotalsV3Response financeTransactionTotalV3(Financev3FinanceTransactionTotalsV3Request request) throws OzonErrorException, IOException;

    /**
     * 销售给法人注册表
     *
     * POST /v1/finance/document-b2b-sales
     */
    CommonCreateReportResponse createDocumentB2BSalesReport(V1CreateDocumentB2BSalesReportRequest request) throws OzonErrorException, IOException;

    /**
     * 销售注册表为 JSON 格式的法人
     *
     * POST /v1/finance/document-b2b-sales/json
     */
    V1CreateDocumentB2BSalesJSONReportResponse createDocumentB2BSalesJSONReport(V1CreateDocumentB2BSalesJSONReportRequest request) throws OzonErrorException, IOException;

    /**
     * 互联结报表
     *
     * POST /v1/finance/mutual-settlement
     */
    CommonCreateReportResponse createMutualSettlementReport(V1CreateMutualSettlementReportRequest request) throws OzonErrorException, IOException;

    /**
     * 购买的商品报表
     *
     * POST /v1/finance/products/buyout
     */
    V1GetFinanceProductsBuyoutResponse getFinanceProductsBuyout(V1GetFinanceProductsBuyoutRequest request) throws OzonErrorException, IOException;

    /**
     * 赔偿报表
     *
     * POST /v1/finance/compensation
     */
    CreateReportResponse getCompensationReport(V1GetCompensationReportRequest request) throws OzonErrorException, IOException;

    /**
     * 退款报表
     *
     * POST /v1/finance/decompensation
     */
    CreateReportResponse getDecompensationReport(V1GetDecompensationReportRequest request) throws OzonErrorException, IOException;

}
