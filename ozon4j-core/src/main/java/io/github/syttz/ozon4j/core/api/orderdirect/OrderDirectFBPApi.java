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
     * 取消输送
     *
     * POST /v1/fbp/order/direct/cancel
     */
    V1FbpOrderDirectCancelResponse fbpOrderDirectCancel(V1FbpOrderDirectCancelRequest request) throws OzonErrorException, IOException;

    /**
     * 更新卖家的力量的交付信息
     *
     * POST /v1/fbp/order/direct/seller-dlv/edit
     */
    V1FbpOrderDirectSellerDlvEditResponse fbpOrderDirectSellerDlvEdit(V1FbpOrderDirectSellerDlvEditRequest request) throws OzonErrorException, IOException;

    /**
     * 更新第三方交通公司的运输信息
     *
     * POST /v1/fbp/order/direct/tpl-dlv/edit
     */
    Fbpv1FbpOrderDirectTplDlvEditResponse fbpOrderDirectTplDlvEdit(Fbpv1FbpOrderDirectTplDlvEditRequest request) throws OzonErrorException, IOException;

    /**
     * 在交付申请中删除时段
     *
     * POST /v1/fbp/order/direct/timeslot/edit
     */
    V1FbpEditTimeslotResponse fbpEditTimeslot(V1FbpEditTimeslotRequest request) throws OzonErrorException, IOException;

    /**
     * 获取时间段列表
     *
     * POST /v1/fbp/order/direct/timeslot/list
     */
    V1FbpAvailableTimeslotListResponse fbpAvailableTimeslotList(V1FbpAvailableTimeslotListRequest request) throws OzonErrorException, IOException;

}
