package io.github.syttz.ozon4j.core.api.brandapi;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.brandapi.BrandBrandCompanyCertificationListRequest;
import io.github.syttz.ozon4j.model.brandapi.BrandBrandCompanyCertificationListResponse;
import java.io.IOException;

/**
 * BrandAPI 相关接口（由 paths 生成）
 *
 * 共 1 个同步方法，失败抛 OzonErrorException。
 */
public interface BrandAPIApi {

    /**
     * Список сертифицируемых брендов
     *
     * POST /v1/brand/company-certification/list
     */
    BrandBrandCompanyCertificationListResponse brandCompanyCertificationList(BrandBrandCompanyCertificationListRequest request) throws OzonErrorException, IOException;

}
