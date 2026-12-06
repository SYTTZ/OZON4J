package io.github.syttz.ozon4j.core.api.orderdirect;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.orderdirect.Fbpv1FbpOrderDirectTplDlvEditRequest;
import io.github.syttz.ozon4j.model.orderdirect.Fbpv1FbpOrderDirectTplDlvEditResponse;
import io.github.syttz.ozon4j.model.orderdirect.V1FbpAvailableTimeslotListRequest;
import io.github.syttz.ozon4j.model.orderdirect.V1FbpAvailableTimeslotListResponse;
import io.github.syttz.ozon4j.model.orderdirect.V1FbpEditTimeslotRequest;
import io.github.syttz.ozon4j.model.orderdirect.V1FbpEditTimeslotResponse;
import io.github.syttz.ozon4j.model.orderdirect.V1FbpOrderDirectCancelRequest;
import io.github.syttz.ozon4j.model.orderdirect.V1FbpOrderDirectCancelResponse;
import io.github.syttz.ozon4j.model.orderdirect.V1FbpOrderDirectSellerDlvEditRequest;
import io.github.syttz.ozon4j.model.orderdirect.V1FbpOrderDirectSellerDlvEditResponse;
import java.io.IOException;

/**
 * OrderDirectFBP 相关接口（由 paths 生成）
 *
 * 共 5 个同步方法，失败抛 OzonErrorException。
 */
public interface OrderDirectFBPApi {

    /**
     * Отменить поставку
     *
     * POST /v1/fbp/order/direct/cancel
     */
    V1FbpOrderDirectCancelResponse fbpOrderDirectCancel(V1FbpOrderDirectCancelRequest request) throws OzonErrorException, IOException;

    /**
     * Обновить информацию о доставке силами продавца
     *
     * POST /v1/fbp/order/direct/seller-dlv/edit
     */
    V1FbpOrderDirectSellerDlvEditResponse fbpOrderDirectSellerDlvEdit(V1FbpOrderDirectSellerDlvEditRequest request) throws OzonErrorException, IOException;

    /**
     * Обновить информацию о доставке сторонней транспортной компанией
     *
     * POST /v1/fbp/order/direct/tpl-dlv/edit
     */
    Fbpv1FbpOrderDirectTplDlvEditResponse fbpOrderDirectTplDlvEdit(Fbpv1FbpOrderDirectTplDlvEditRequest request) throws OzonErrorException, IOException;

    /**
     * Отредактировать таймслот в заявке на поставку
     *
     * POST /v1/fbp/order/direct/timeslot/edit
     */
    V1FbpEditTimeslotResponse fbpEditTimeslot(V1FbpEditTimeslotRequest request) throws OzonErrorException, IOException;

    /**
     * Получить список таймслотов для поставки
     *
     * POST /v1/fbp/order/direct/timeslot/list
     */
    V1FbpAvailableTimeslotListResponse fbpAvailableTimeslotList(V1FbpAvailableTimeslotListRequest request) throws OzonErrorException, IOException;

}
