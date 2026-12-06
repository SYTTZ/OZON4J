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
     * Количество возвратов FBS
     *
     * POST /v1/returns/company/fbs/info
     */
    V1ReturnsCompanyFbsInfoResponse returnsCompanyFBSInfo(V1ReturnsCompanyFbsInfoRequest request) throws OzonErrorException, IOException;

    /**
     * Проверить возможность получения возвратных отгрузок по штрихкоду
     *
     * POST /v1/return/giveout/is-enabled
     */
    V1GiveoutIsEnabledResponse giveoutIsEnabled(V1Empty request) throws OzonErrorException, IOException;

    /**
     * Список возвратных отгрузок
     *
     * POST /v1/return/giveout/list
     */
    V1GiveoutListResponse giveoutList(V1GiveoutListRequest request) throws OzonErrorException, IOException;

    /**
     * Информация о возвратной отгрузке
     *
     * POST /v1/return/giveout/info
     */
    V1GiveoutInfoResponse giveoutInfo(V1GiveoutInfoRequest request) throws OzonErrorException, IOException;

    /**
     * Значение штрихкода для возвратных отгрузок
     *
     * POST /v1/return/giveout/barcode
     */
    V1GiveoutGetBarcodeResponse giveoutGetBarcode(V1Empty request) throws OzonErrorException, IOException;

    /**
     * Штрихкод для получения возвратной отгрузки в формате PDF
     *
     * POST /v1/return/giveout/get-pdf
     *
     * 二进制响应（如 PDF/PNG），以 Base64 文本返回。
     */
    String giveoutGetPDF(V1Empty request) throws OzonErrorException, IOException;

    /**
     * Штрихкод для получения возвратной отгрузки в формате PNG
     *
     * POST /v1/return/giveout/get-png
     *
     * 二进制响应（如 PDF/PNG），以 Base64 文本返回。
     */
    String giveoutGetPNG(V1Empty request) throws OzonErrorException, IOException;

    /**
     * Сгенерировать новый штрихкод
     *
     * POST /v1/return/giveout/barcode-reset
     *
     * 二进制响应（如 PDF/PNG），以 Base64 文本返回。
     */
    String giveoutBarcodeReset(V1Empty request) throws OzonErrorException, IOException;

}
