package io.github.syttz.ozon4j.core.api.performance.vendor.impl;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.core.impl.OzonClientImplSupport;
import io.github.syttz.ozon4j.model.performance.vendor.ExtorganisationGetVendorTagResponse;
import io.github.syttz.ozon4j.model.performance.vendor.ExtstatVendorStatisticsReportsList;
import io.github.syttz.ozon4j.model.performance.vendor.ExtstatVendorStatisticsRequest;
import io.github.syttz.ozon4j.model.performance.vendor.ExtstatVendorStatisticsRequestID;
import io.github.syttz.ozon4j.model.performance.vendor.ExtstatVendorStatisticsResponse;
import io.github.syttz.ozon4j.core.api.performance.vendor.VendorApi;
import java.io.IOException;

/**
 * VendorApi 的默认实现（OkHttp 异步）
 */
public class VendorApiImpl implements VendorApi {

    private final OzonHttpClient httpClient;

    public VendorApiImpl(OzonHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    /** 每次调用创建一个执行器（无状态）。 */
    private <T> io.github.syttz.ozon4j.core.http.RequestExecutor<T, Object> newRequestExecutor(Class<T> type) {
        return httpClient.newExecutor(type);
    }

    @Override
    public ExtstatVendorStatisticsRequestID vendorStatisticsSubmitRequest(ExtstatVendorStatisticsRequest request) throws OzonErrorException, IOException {
        return newRequestExecutor(io.github.syttz.ozon4j.model.performance.vendor.ExtstatVendorStatisticsRequestID.class).execute("/api/client/vendors/statistics", request);
    }

    @Override
    public ExtstatVendorStatisticsReportsList vendorStatisticsListReports(Long page, Long pageSize) throws OzonErrorException, IOException {
        return httpClient.get(io.github.syttz.ozon4j.core.http.UrlBuilder.query("/api/client/vendors/statistics/list", "page", page, "pageSize", pageSize), io.github.syttz.ozon4j.model.performance.vendor.ExtstatVendorStatisticsReportsList.class);
    }

    @Override
    public ExtstatVendorStatisticsResponse vendorStatisticsCheck(String UUID, Boolean vendor) throws OzonErrorException, IOException {
        return httpClient.get(io.github.syttz.ozon4j.core.http.UrlBuilder.query("/api/client/vendors/statistics/" + io.github.syttz.ozon4j.core.http.UrlBuilder.encode(UUID) + "", "vendor", vendor), io.github.syttz.ozon4j.model.performance.vendor.ExtstatVendorStatisticsResponse.class);
    }

    @Override
    public ExtorganisationGetVendorTagResponse getVendorTag(String orgId) throws OzonErrorException, IOException {
        return httpClient.get(io.github.syttz.ozon4j.core.http.UrlBuilder.query("/api/client/organisation/vendor_tag", "orgId", orgId), io.github.syttz.ozon4j.model.performance.vendor.ExtorganisationGetVendorTagResponse.class);
    }

}
