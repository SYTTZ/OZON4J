package io.github.syttz.ozon4j.core.api;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.http.HttpClientKind;
import io.github.syttz.ozon4j.core.http.OzonHttpClient;
import java.io.IOException;


/**
 * Ozon 客户端门面：统一入口，下分 Seller / Performance 两个子类型。
 *
 * <p>领域 Service 通过子类型访问：{@code client.seller()} 与
 * {@code client.performance()}；通用兜底 {@code post/postRaw} 支持文档中尚未封装的接口。</p>
 */
public interface OzonClient extends AutoCloseable {

    /**
     * Seller API 子类型：包含全部 Seller 领域 Service（{@link SellerClient}）。
     *
     * <p>示例：{@code client.seller().sellerInfoApi().sellerInfo()}</p>
     */
    SellerClient seller();

    /**
     * Performance API（营销/广告）子类型：6 个领域 Service（{@link PerformanceClient}）。
     *
     * <p>需要 {@code OzonClientConfig} 中配置了 Performance 凭据（clientId / clientSecret），
     * 否则调用时会抛出明确错误。</p>
     */
    PerformanceClient performance();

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
    HttpClientKind getHttpClientKind();

    /** 关闭底层连接池。 */
    @Override
    void close();
}
