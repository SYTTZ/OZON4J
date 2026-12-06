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
     * 关于FBO和FBS回报的信息
     *
     * POST /v1/returns/list
     */
    V1GetReturnsListResponse returnsList(V1GetReturnsListRequest request) throws OzonErrorException, IOException;

    /**
     * 获取自动利用变更历史
     *
     * POST /v1/returns/settings/utilization/history
     */
    V1ReturnsSettingsUtilizationHistoryResponse utilizationHistory() throws OzonErrorException, IOException;

    /**
     * 获取自动使用设置
     *
     * POST /v1/returns/settings/utilization/info
     */
    V1ReturnsSettingsUtilizationInfoResponse utilizationInfo() throws OzonErrorException, IOException;

    /**
     * 更新自动使用设置
     *
     * POST /v1/returns/settings/utilization/update
     *
     * 文档未声明成功响应结构，只关心成功/失败。
     */
    OzonHttpClient.Empty utilizationUpdate(V1ReturnsSettingsUtilizationUpdateRequest request) throws OzonErrorException, IOException;

}
