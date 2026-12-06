package io.github.syttz.ozon4j.core.api.returnsapi;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.returnsapi.V1GetReturnsListRequest;
import io.github.syttz.ozon4j.model.returnsapi.V1GetReturnsListResponse;
import io.github.syttz.ozon4j.model.returnsapi.V1ReturnsSettingsUtilizationHistoryResponse;
import io.github.syttz.ozon4j.model.returnsapi.V1ReturnsSettingsUtilizationInfoResponse;
import io.github.syttz.ozon4j.model.returnsapi.V1ReturnsSettingsUtilizationUpdateRequest;
import java.io.IOException;

/**
 * ReturnsAPI 相关接口（由 paths 生成）
 *
 * 共 4 个同步方法，失败抛 OzonErrorException。
 */
public interface ReturnsAPIApi {

    /**
     * Информация о возвратах FBO и FBS
     *
     * POST /v1/returns/list
     */
    V1GetReturnsListResponse returnsList(V1GetReturnsListRequest request) throws OzonErrorException, IOException;

    /**
     * Получить историю изменений автоутилизации
     *
     * POST /v1/returns/settings/utilization/history
     */
    V1ReturnsSettingsUtilizationHistoryResponse utilizationHistory() throws OzonErrorException, IOException;

    /**
     * Получить настройки автоутилизации
     *
     * POST /v1/returns/settings/utilization/info
     */
    V1ReturnsSettingsUtilizationInfoResponse utilizationInfo() throws OzonErrorException, IOException;

    /**
     * Обновить настройки автоутилизации
     *
     * POST /v1/returns/settings/utilization/update
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty utilizationUpdate(V1ReturnsSettingsUtilizationUpdateRequest request) throws OzonErrorException, IOException;

}
