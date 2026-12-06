package io.github.syttz.ozon4j.core.api.draftdrop;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffCreateRequest;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffCreateResponse;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffDeleteRequest;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffDeleteResponse;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffDlvEditRequest;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffDlvEditResponse;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffPointListRequest;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffPointListResponse;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffPointTimetableRequest;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffPointTimetableResponse;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffProductValidateRequest;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffProductValidateResponse;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffProvinceListRequest;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffProvinceListResponse;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffRegistrateRequest;
import io.github.syttz.ozon4j.model.draftdrop.V1FbpDraftDropOffRegistrateResponse;
import java.io.IOException;

/**
 * DraftDropOffFBP 相关接口（由 paths 生成）
 *
 * 共 8 个同步方法，失败抛 OzonErrorException。
 */
public interface DraftDropOffFBPApi {

    /**
     * 创建一个图案,送到下降点
     *
     * POST /v1/fbp/draft/drop-off/create
     */
    V1FbpDraftDropOffCreateResponse fbpDraftDropOffCreate(V1FbpDraftDropOffCreateRequest request) throws OzonErrorException, IOException;

    /**
     * 删除到达下降点的图案
     *
     * POST /v1/fbp/draft/drop-off/delete
     */
    V1FbpDraftDropOffDeleteResponse fbpDraftDropOffDelete(V1FbpDraftDropOffDeleteRequest request) throws OzonErrorException, IOException;

    /**
     * 删除输送细节,以下载图
     *
     * POST /v1/fbp/draft/drop-off/dlv/edit
     */
    V1FbpDraftDropOffDlvEditResponse fbpDraftDropOffDlvEdit(V1FbpDraftDropOffDlvEditRequest request) throws OzonErrorException, IOException;

    /**
     * 将图案转换为现行供应
     *
     * POST /v1/fbp/draft/drop-off/registrate
     */
    V1FbpDraftDropOffRegistrateResponse fbpDraftDropOffRegistrate(V1FbpDraftDropOffRegistrateRequest request) throws OzonErrorException, IOException;

    /**
     * 获取省份名单
     *
     * POST /v1/fbp/draft/drop-off/province/list
     */
    V1FbpDraftDropOffProvinceListResponse fbpDraftDropOffProvinceList(V1FbpDraftDropOffProvinceListRequest request) throws OzonErrorException, IOException;

    /**
     * 获取省份的停机点列表
     *
     * POST /v1/fbp/draft/drop-off/point/list
     */
    V1FbpDraftDropOffPointListResponse fbpDraftDropOffPointList(V1FbpDraftDropOffPointListRequest request) throws OzonErrorException, IOException;

    /**
     * 获取点的工作日程
     *
     * POST /v1/fbp/draft/drop-off/point/timetable
     */
    V1FbpDraftDropOffPointTimetableResponse fbpDraftDropOffPointTimetable(V1FbpDraftDropOffPointTimetableRequest request) throws OzonErrorException, IOException;

    /**
     * 查看合伙人仓库可以接受的商品列表
     *
     * POST /v1/fbp/draft/drop-off/product/validate
     */
    V1FbpDraftDropOffProductValidateResponse fbpDraftDropOffProductValidate(V1FbpDraftDropOffProductValidateRequest request) throws OzonErrorException, IOException;

}
