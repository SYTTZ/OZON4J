package io.github.syttz.ozon4j.core.api.rfbsreturns;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.rfbsreturns.V1ReturnsRfbsActionSetRequest;
import io.github.syttz.ozon4j.model.rfbsreturns.V2ReturnsRfbsGetRequest;
import io.github.syttz.ozon4j.model.rfbsreturns.V2ReturnsRfbsGetResponse;
import io.github.syttz.ozon4j.model.rfbsreturns.V2ReturnsRfbsListRequest;
import io.github.syttz.ozon4j.model.rfbsreturns.V2ReturnsRfbsListResponse;
import java.io.IOException;

/**
 * RFBSReturnsAPI 相关接口（由 paths 生成）
 *
 * 共 3 个同步方法，失败抛 OzonErrorException。
 */
public interface RFBSReturnsAPIApi {

    /**
     * Список заявок на возврат
     *
     * POST /v2/returns/rfbs/list
     */
    V2ReturnsRfbsListResponse returnsRfbsListV2(V2ReturnsRfbsListRequest request) throws OzonErrorException, IOException;

    /**
     * Информация о заявке на возврат
     *
     * POST /v2/returns/rfbs/get
     */
    V2ReturnsRfbsGetResponse returnsRfbsGetV2(V2ReturnsRfbsGetRequest request) throws OzonErrorException, IOException;

    /**
     * Передать доступные действия для rFBS возвратов
     *
     * POST /v1/returns/rfbs/action/set
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty returnsRfbsActionSet(V1ReturnsRfbsActionSetRequest request) throws OzonErrorException, IOException;

}
