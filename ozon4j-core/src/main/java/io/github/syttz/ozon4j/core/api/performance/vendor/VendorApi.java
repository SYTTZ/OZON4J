package io.github.syttz.ozon4j.core.api.performance.vendor;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.http.OzonHttpClients;
import io.github.syttz.ozon4j.model.performance.vendor.ExtorganisationGetVendorTagResponse;
import io.github.syttz.ozon4j.model.performance.vendor.ExtstatVendorStatisticsReportsList;
import io.github.syttz.ozon4j.model.performance.vendor.ExtstatVendorStatisticsRequest;
import io.github.syttz.ozon4j.model.performance.vendor.ExtstatVendorStatisticsRequestID;
import io.github.syttz.ozon4j.model.performance.vendor.ExtstatVendorStatisticsResponse;
import java.io.IOException;

/**
 * Vendor 相关接口（由 paths 生成）
 *
 * 共 4 个同步方法，失败抛 OzonErrorException。
 */
public interface VendorApi {

    /**
     * Отчёт с аналитикой внешнего трафика
     *
     * POST /api/client/vendors/statistics
     */
    ExtstatVendorStatisticsRequestID vendorStatisticsSubmitRequest(ExtstatVendorStatisticsRequest request) throws OzonErrorException, IOException;

    /**
     * Список запрошенных отчётов с аналитикой внешнего трафика
     *
     * GET /api/client/vendors/statistics/list
     */
    ExtstatVendorStatisticsReportsList vendorStatisticsListReports(Long page, Long pageSize) throws OzonErrorException, IOException;

    /**
     * Информация об отчёте по UUID
     *
     * GET /api/client/vendors/statistics/{UUID}
     */
    ExtstatVendorStatisticsResponse vendorStatisticsCheck(String UUID, Boolean vendor) throws OzonErrorException, IOException;

    /**
     * Метка организации для внешних рекламных кампаний
     *
     * GET /api/client/organisation/vendor_tag
     */
    ExtorganisationGetVendorTagResponse getVendorTag(String orgId) throws OzonErrorException, IOException;

}
