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
     * Добавить трек-номера
     *
     * POST /v2/fbs/posting/tracking-number/set
     */
    PostingFbsPostingMoveStatusResponse fbsPostingTrackingNumberSet(PostingFbsPostingTrackingNumberSetRequest request) throws OzonErrorException, IOException;

    /**
     * Изменить статус на «Доставляется»
     *
     * POST /v2/fbs/posting/delivering
     */
    PostingFbsPostingMoveStatusResponse fbsPostingDelivering(PostingFbsPostingDeliveringRequest request) throws OzonErrorException, IOException;

    /**
     * Изменить статус на «Последняя миля»
     *
     * POST /v2/fbs/posting/last-mile
     */
    PostingFbsPostingMoveStatusResponse fbsPostingLastMile(PostingFbsPostingLastMileRequest request) throws OzonErrorException, IOException;

    /**
     * Изменить статус на «Доставлено»
     *
     * POST /v2/fbs/posting/delivered
     */
    PostingFbsPostingMoveStatusResponse fbsPostingDelivered(PostingFbsPostingDeliveredRequest request) throws OzonErrorException, IOException;

    /**
     * Доступные даты для переноса доставки
     *
     * POST /v1/posting/fbs/timeslot/change-restrictions
     */
    V1PostingFbsTimeslotChangeRestrictionsResponse postingTimeslotChangeRestrictions(V1PostingFbsTimeslotChangeRestrictionsRequest request) throws OzonErrorException, IOException;

    /**
     * Перенести дату доставки
     *
     * POST /v1/posting/fbs/timeslot/set
     */
    V1PostingFbsTimeslotSetResponse setPostingTimeslot(V1PostingFbsTimeslotSetRequest request) throws OzonErrorException, IOException;

    /**
     * Уточнить дату отгрузки отправления
     *
     * POST /v1/posting/cutoff/set
     */
    V1SetPostingCutoffResponse setPostingCutoff(V1SetPostingCutoffRequest request) throws OzonErrorException, IOException;

}
