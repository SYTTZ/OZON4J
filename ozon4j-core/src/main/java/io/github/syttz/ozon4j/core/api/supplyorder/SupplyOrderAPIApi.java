package io.github.syttz.ozon4j.core.api.supplyorder;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActAcceptRequest;
import io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActAcceptResponse;
import io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActAcceptStatusRequest;
import io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActAcceptStatusResponse;
import io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActProductGetRequest;
import io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActProductGetResponse;
import io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActSummaryGetRequest;
import io.github.syttz.ozon4j.model.supplyorder.Supplyorderv1SupplyOrderActSummaryGetResponse;
import java.io.IOException;

/**
 * SupplyOrderAPI 相关接口（由 paths 生成）
 *
 * 共 4 个同步方法，失败抛 OzonErrorException。
 */
public interface SupplyOrderAPIApi {

    /**
     * 获取有关文件的信息
     *
     * POST /v1/supply-order/act/summary/get
     */
    Supplyorderv1SupplyOrderActSummaryGetResponse supplyOrderActSummaryGet(Supplyorderv1SupplyOrderActSummaryGetRequest request) throws OzonErrorException, IOException;

    /**
     * 在文件中获取有关商品的信息
     *
     * POST /v1/supply-order/act/product/get
     */
    Supplyorderv1SupplyOrderActProductGetResponse supplyOrderActProductGet(Supplyorderv1SupplyOrderActProductGetRequest request) throws OzonErrorException, IOException;

    /**
     * 同意一个行为
     *
     * POST /v1/supply-order/act/accept
     */
    Supplyorderv1SupplyOrderActAcceptResponse supplyOrderActAccept(Supplyorderv1SupplyOrderActAcceptRequest request) throws OzonErrorException, IOException;

    /**
     * 获得协议状态
     *
     * POST /v1/supply-order/act/accept/status
     */
    Supplyorderv1SupplyOrderActAcceptStatusResponse supplyOrderActAcceptStatus(Supplyorderv1SupplyOrderActAcceptStatusRequest request) throws OzonErrorException, IOException;

}
