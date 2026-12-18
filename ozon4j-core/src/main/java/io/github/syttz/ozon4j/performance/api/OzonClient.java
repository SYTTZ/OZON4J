package io.github.syttz.ozon4j.performance.api;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import io.github.syttz.ozon4j.performance.api.ad.AdApi;
import io.github.syttz.ozon4j.performance.api.campaign.CampaignApi;
import io.github.syttz.ozon4j.performance.api.product.ProductApi;
import io.github.syttz.ozon4j.performance.api.searchpromo.SearchPromoApi;
import io.github.syttz.ozon4j.performance.api.statistics.StatisticsApi;
import io.github.syttz.ozon4j.performance.api.vendor.VendorApi;
import java.io.IOException;

/**
 * Ozon Seller API 客户端门面
 *
 * 获取子 Service：6 个领域；通用兜底 post/get 支持文档中尚未封装的接口。
 */
public interface OzonClient extends AutoCloseable {

    /** Campaign */
    CampaignApi campaignApi();

    /** Statistics */
    StatisticsApi statisticsApi();

    /** Ad */
    AdApi adApi();

    /** Product */
    ProductApi productApi();

    /** Search-Promo */
    SearchPromoApi searchPromoApi();

    /** Vendor */
    VendorApi vendorApi();

    // ------------------------------------------------------------------ 通用兜底

    /**
     * 通用 POST：请求体任意对象（POJO / Map / JSON 字符串），以 responseType 解析成功响应。
     * 用于 Ozon 新增但本 SDK 尚未生成方法的接口。
     */
    <T> T post(String path, Object body, Class<T> responseType) throws OzonErrorException;

    /** 通用 POST：只关心成功/失败（文档中成功响应未声明结构时）。 */
    OzonHttpClient.Empty post(String path, Object body) throws OzonErrorException;

    /** 通用 POST：返回原始响应文本，自行解析。 */
    String postRaw(String path, Object body) throws OzonErrorException;

    // ------------------------------------------------------------------ 运行时配置

    /** 设置重试次数，对后续调用生效。 */
    void setMaxRetryTimes(int maxRetryTimes);

    /** 设置指数退避基准毫秒。 */
    void setRetrySleepMillis(long retrySleepMillis);

    /** 当前使用的 HTTP 实现。 */
    io.github.syttz.ozon4j.core.http.HttpClientKind getHttpClientKind();

    /** 关闭底层连接池。 */
    @Override
    void close();
}
