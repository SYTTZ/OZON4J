package com.syt.ozon4j.core.api.orderpickup;

import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.http.OzonHttpClient;
import com.syt.ozon4j.core.http.OzonHttpClients;
import com.syt.ozon4j.model.orderpickup.V1FbpOrderPickUpCancelRequest;
import com.syt.ozon4j.model.orderpickup.V1FbpOrderPickUpCancelResponse;
import com.syt.ozon4j.model.orderpickup.V1FbpOrderPickUpDlvEditRequest;
import com.syt.ozon4j.model.orderpickup.V1FbpOrderPickUpDlvEditResponse;
import java.io.IOException;

/**
 * OrderPickupFBP 相关接口（由 paths 生成）
 *
 * 共 2 个同步方法，失败抛 OzonErrorException。
 */
public interface OrderPickupFBPApi {

    /**
     * Отменить pick-up поставку
     *
     * POST /v1/fbp/order/pick-up/cancel
     */
    V1FbpOrderPickUpCancelResponse fbpOrderPickUpCancel(V1FbpOrderPickUpCancelRequest request) throws OzonErrorException, IOException;

    /**
     * Изменить данные о точке забора
     *
     * POST /v1/fbp/order/pick-up/dlv/edit
     */
    V1FbpOrderPickUpDlvEditResponse fbpOrderPickUpDlvEdit(V1FbpOrderPickUpDlvEditRequest request) throws OzonErrorException, IOException;

}
