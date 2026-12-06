package io.github.syttz.ozon4j.core.api.cancellationapi;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.cancellationapi.V2GetConditionalCancellationListV2Request;
import io.github.syttz.ozon4j.model.cancellationapi.V2GetConditionalCancellationListV2Response;
import java.io.IOException;

/**
 * CancellationAPI 相关接口（由 paths 生成）
 *
 * 共 3 个同步方法，失败抛 OzonErrorException。
 */
public interface CancellationAPIApi {

    /**
     * Получить список заявок на отмену rFBS
     *
     * POST /v2/conditional-cancellation/list
     */
    V2GetConditionalCancellationListV2Response getConditionalCancellationListV2(V2GetConditionalCancellationListV2Request request) throws OzonErrorException, IOException;

    /**
     * Подтвердить заявку на отмену rFBS
     *
     * POST /v2/conditional-cancellation/approve
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty conditionalCancellationApproveV2() throws OzonErrorException, IOException;

    /**
     * Отклонить заявку на отмену rFBS
     *
     * POST /v2/conditional-cancellation/reject
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty conditionalCancellationRejectV2() throws OzonErrorException, IOException;

}
