package io.github.syttz.ozon4j.core.api.sellerinfo;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.sellerinfo.V1SellerInfoResponse;
import io.github.syttz.ozon4j.model.sellerinfo.V1SellerOzonLogisticsInfoResponse;
import java.io.IOException;

/**
 * SellerInfo 相关接口（由 paths 生成）
 *
 * 共 2 个同步方法，失败抛 OzonErrorException。
 */
public interface SellerInfoApi {

    /**
     * 卖家办公室的信息
     *
     * POST /v1/seller/info
     */
    V1SellerInfoResponse sellerInfo() throws OzonErrorException, IOException;

    /**
     * 关于连接Ozon的信息
     *
     * POST /v1/seller/ozon-logistics/info
     */
    V1SellerOzonLogisticsInfoResponse sellerOzonLogisticsInfo() throws OzonErrorException, IOException;

}
