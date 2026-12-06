package io.github.syttz.ozon4j.core.api.deliveryrfbs;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingDeliveredRequest;
import io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingDeliveringRequest;
import io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingLastMileRequest;
import io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingMoveStatusResponse;
import io.github.syttz.ozon4j.model.deliveryrfbs.PostingFbsPostingTrackingNumberSetRequest;
import io.github.syttz.ozon4j.model.deliveryrfbs.V1PostingFbsTimeslotChangeRestrictionsRequest;
import io.github.syttz.ozon4j.model.deliveryrfbs.V1PostingFbsTimeslotChangeRestrictionsResponse;
import io.github.syttz.ozon4j.model.deliveryrfbs.V1PostingFbsTimeslotSetRequest;
import io.github.syttz.ozon4j.model.deliveryrfbs.V1PostingFbsTimeslotSetResponse;
import io.github.syttz.ozon4j.model.deliveryrfbs.V1SetPostingCutoffRequest;
import io.github.syttz.ozon4j.model.deliveryrfbs.V1SetPostingCutoffResponse;
import java.io.IOException;

/**
 * DeliveryrFBS 相关接口（由 paths 生成）
 *
 * 共 7 个同步方法，失败抛 OzonErrorException。
 */
public interface DeliveryrFBSApi {

    /**
     * 添加轨迹号码
     *
     * POST /v2/fbs/posting/tracking-number/set
     */
    PostingFbsPostingMoveStatusResponse fbsPostingTrackingNumberSet(PostingFbsPostingTrackingNumberSetRequest request) throws OzonErrorException, IOException;

    /**
     * 转换到 可供货单
     *
     * POST /v2/fbs/posting/delivering
     */
    PostingFbsPostingMoveStatusResponse fbsPostingDelivering(PostingFbsPostingDeliveringRequest request) throws OzonErrorException, IOException;

    /**
     * 改变状态为 最后一英里
     *
     * POST /v2/fbs/posting/last-mile
     */
    PostingFbsPostingMoveStatusResponse fbsPostingLastMile(PostingFbsPostingLastMileRequest request) throws OzonErrorException, IOException;

    /**
     * 转换到 已供货单
     *
     * POST /v2/fbs/posting/delivered
     */
    PostingFbsPostingMoveStatusResponse fbsPostingDelivered(PostingFbsPostingDeliveredRequest request) throws OzonErrorException, IOException;

    /**
     * 延迟交付的可用日期
     *
     * POST /v1/posting/fbs/timeslot/change-restrictions
     */
    V1PostingFbsTimeslotChangeRestrictionsResponse postingTimeslotChangeRestrictions(V1PostingFbsTimeslotChangeRestrictionsRequest request) throws OzonErrorException, IOException;

    /**
     * 延迟到到达日期
     *
     * POST /v1/posting/fbs/timeslot/set
     */
    V1PostingFbsTimeslotSetResponse setPostingTimeslot(V1PostingFbsTimeslotSetRequest request) throws OzonErrorException, IOException;

    /**
     * 指定发送日期
     *
     * POST /v1/posting/cutoff/set
     */
    V1SetPostingCutoffResponse setPostingCutoff(V1SetPostingCutoffRequest request) throws OzonErrorException, IOException;

}
