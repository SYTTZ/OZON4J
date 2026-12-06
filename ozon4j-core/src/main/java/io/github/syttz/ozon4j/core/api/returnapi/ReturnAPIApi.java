package io.github.syttz.ozon4j.core.api.returnapi;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.pricingstrategy.V1Empty;
import io.github.syttz.ozon4j.model.returnapi.V1GiveoutGetBarcodeResponse;
import io.github.syttz.ozon4j.model.returnapi.V1GiveoutInfoRequest;
import io.github.syttz.ozon4j.model.returnapi.V1GiveoutInfoResponse;
import io.github.syttz.ozon4j.model.returnapi.V1GiveoutIsEnabledResponse;
import io.github.syttz.ozon4j.model.returnapi.V1GiveoutListRequest;
import io.github.syttz.ozon4j.model.returnapi.V1GiveoutListResponse;
import io.github.syttz.ozon4j.model.returnapi.V1ReturnsCompanyFbsInfoRequest;
import io.github.syttz.ozon4j.model.returnapi.V1ReturnsCompanyFbsInfoResponse;
import java.io.IOException;

/**
 * ReturnAPI 相关接口（由 paths 生成）
 *
 * 共 8 个同步方法，失败抛 OzonErrorException。
 */
public interface ReturnAPIApi {

    /**
     * 收回的数量
     *
     * POST /v1/returns/company/fbs/info
     */
    V1ReturnsCompanyFbsInfoResponse returnsCompanyFBSInfo(V1ReturnsCompanyFbsInfoRequest request) throws OzonErrorException, IOException;

    /**
     * 检查通过条码获得回运的可能性
     *
     * POST /v1/return/giveout/is-enabled
     */
    V1GiveoutIsEnabledResponse giveoutIsEnabled(V1Empty request) throws OzonErrorException, IOException;

    /**
     * 返回货物列表
     *
     * POST /v1/return/giveout/list
     */
    V1GiveoutListResponse giveoutList(V1GiveoutListRequest request) throws OzonErrorException, IOException;

    /**
     * 返回货物的信息
     *
     * POST /v1/return/giveout/info
     */
    V1GiveoutInfoResponse giveoutInfo(V1GiveoutInfoRequest request) throws OzonErrorException, IOException;

    /**
     * 返回发货的条码值
     *
     * POST /v1/return/giveout/barcode
     */
    V1GiveoutGetBarcodeResponse giveoutGetBarcode(V1Empty request) throws OzonErrorException, IOException;

    /**
     * 获取返回货物的编码
     *
     * POST /v1/return/giveout/get-pdf
     */
    byte[] giveoutGetPDF(V1Empty request) throws OzonErrorException, IOException;

    /**
     * 获取返回 PNG 格式的条码
     *
     * POST /v1/return/giveout/get-png
     */
    byte[] giveoutGetPNG(V1Empty request) throws OzonErrorException, IOException;

    /**
     * 创建新的字符串
     *
     * POST /v1/return/giveout/barcode-reset
     */
    byte[] giveoutBarcodeReset(V1Empty request) throws OzonErrorException, IOException;

}
