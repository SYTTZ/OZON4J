package io.github.syttz.ozon4j.core.api.orderdrop;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffCancelRequest;
import io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffCancelResponse;
import io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffDlvEditRequest;
import io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffDlvEditResponse;
import io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffTimetableRequest;
import io.github.syttz.ozon4j.model.orderdrop.V1FbpOrderDropOffTimetableResponse;
import java.io.IOException;

/**
 * OrderDropOffFBP 相关接口（由 paths 生成）
 *
 * 共 3 个同步方法，失败抛 OzonErrorException。
 */
public interface OrderDropOffFBPApi {

    /**
     * Отменить поставку drop-off
     *
     * POST /v1/fbp/order/drop-off/cancel
     */
    V1FbpOrderDropOffCancelResponse fbpOrderDropOffCancel(V1FbpOrderDropOffCancelRequest request) throws OzonErrorException, IOException;

    /**
     * Отредактировать информацию о поставке на drop-off пункт
     *
     * POST /v1/fbp/order/drop-off/dlv/edit
     */
    V1FbpOrderDropOffDlvEditResponse fbpOrderDropOffDlvEdit(V1FbpOrderDropOffDlvEditRequest request) throws OzonErrorException, IOException;

    /**
     * Получить график работы drop-off пункта
     *
     * POST /v1/fbp/order/drop-off/timetable
     */
    V1FbpOrderDropOffTimetableResponse fbpOrderDropOffTimetable(V1FbpOrderDropOffTimetableRequest request) throws OzonErrorException, IOException;

}
