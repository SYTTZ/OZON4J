package io.github.syttz.ozon4j.core.api.deliveryfbpdraft;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.deliveryfbpdraft.V1FbpDraftGetRequest;
import io.github.syttz.ozon4j.model.deliveryfbpdraft.V1FbpDraftGetResponse;
import io.github.syttz.ozon4j.model.deliveryfbpdraft.V1FbpDraftListRequest;
import io.github.syttz.ozon4j.model.deliveryfbpdraft.V1FbpDraftListResponse;
import io.github.syttz.ozon4j.model.deliveryfbpdraft.V1FbpWarehouseListResponse;
import java.io.IOException;

/**
 * DeliveryFBPDraft 相关接口（由 paths 生成）
 *
 * 共 3 个同步方法，失败抛 OzonErrorException。
 */
public interface DeliveryFBPDraftApi {

    /**
     * 获取合作仓库的列表
     *
     * POST /v1/fbp/warehouse/list
     */
    V1FbpWarehouseListResponse fbpWarehouseList() throws OzonErrorException, IOException;

    /**
     * 获取有关供应的图案信息
     *
     * POST /v1/fbp/draft/get
     */
    V1FbpDraftGetResponse fbpDraftGet(V1FbpDraftGetRequest request) throws OzonErrorException, IOException;

    /**
     * 供应图表
     *
     * POST /v1/fbp/draft/list
     */
    V1FbpDraftListResponse fbpDraftList(V1FbpDraftListRequest request) throws OzonErrorException, IOException;

}
