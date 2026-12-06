package com.syt.ozon4j.core.http;

import com.syt.ozon4j.core.error.OzonErrorException;
import com.syt.ozon4j.core.result.OzonError;


/**
 * Ozon 请求的 HTTP 执行抽象。
 *
 * <p>与 WxJava 的关系：每种具体实现<b>另行</b>实现 {@link RequestHttp<H,P>}（暴露底层客户端与代理），
 * 本接口只负责"发请求 + 解析 + 抛错"。（{@code OzonHttpClient} 不能直接继承带具体泛型的
 * {@code RequestHttp}，否则各实现无法再指定自己的 {@code <H,P>}。）</p>
 *
 * <p>之前的设计说明：
 * 生成的子 Service 只依赖本接口，具体是 JDK HttpClient 还是 OkHttp 由配置决定。
 *
 * <p>所有方法都是<b>同步阻塞</b>的，失败统一抛 {@link OzonErrorException}，
 * 与 WxJava 的 {@code throws WxErrorException} 一致。</p>
 */
public interface OzonHttpClient extends AutoCloseable {

    /** 发送 POST（没有请求体时发送 {@code {}}，Ozon 大量接口如此）。 */
    <T> T post(String path, Object body, Class<T> responseType) throws OzonErrorException;

    /** 发送 POST，只关心成功/失败（文档未声明成功响应结构）。 */
    Empty post(String path, Object body) throws OzonErrorException;

    /** 发送 POST，返回原始响应文本。 */
    String postRaw(String path, Object body) throws OzonErrorException;

    /** 发送 GET（Ozon 只有 5 个 GET 接口，且都不带 query 参数）。 */
    <T> T get(String path, Class<T> responseType) throws OzonErrorException;

    /**
     * 发送 POST，解析后通过 {@link ResponseHandler} 回调处理（对应 WxJava 的
     * {@code RequestExecutor.execute(uri, data, handler, type)}）。
     *
     * <pre>
     * client.execute("/v1/posting/fbs/list", request, PostingListResponse.class,
     *         resp -&gt; log.info("拿到 {} 条", resp.getResult().getPostings().size()));
     * </pre>
     */
    default <T> void execute(String path, Object body, Class<T> responseType, ResponseHandler<T> handler)
            throws OzonErrorException {
        handler.handle(post(path, body, responseType));
    }

    /** GET 版本的回调重载。 */
    default <T> void executeGet(String path, Class<T> responseType, ResponseHandler<T> handler)
            throws OzonErrorException {
        handler.handle(get(path, responseType));
    }

    /** 当前使用的实现类型，便于排查问题。 */
    HttpClientKind kind();

    /** 创建一个执行器（对应 WxJava 的 {@code SimplePostRequestExecutor.create(requestHttp)}）。 */
    default <T, E> RequestExecutor<T, E> newExecutor(Class<T> responseType) {
        return new DefaultRequestExecutor<>(this, responseType);
    }

    // ---------------------------------------------------------------- 运行时可调（对齐 WxJava 的 setter）

    /** 重试次数；0 表示不重试。对后续调用生效。 */
    void setMaxRetryTimes(int maxRetryTimes);

    int getMaxRetryTimes();

    /** 指数退避基准毫秒数。对后续调用生效。 */
    void setRetrySleepMillis(long retrySleepMillis);

    long getRetrySleepMillis();

    @Override
    void close();

    /**
     * 占位类型：用于"只关心成功/失败"的调用（Ozon 有 41 个接口的成功响应没有建模）。
     * Jackson 反序列化任意 JSON 对象时都会构造它，内容不保留。
     */
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties(ignoreUnknown = true)
    class Empty {
        public Empty() {
        }
    }

    /** 供子类使用的辅助方法。 */
    static OzonErrorException failure(int httpStatus, String message) {
        return new OzonErrorException(OzonError.builder()
                .httpStatus(httpStatus)
                .code(-1)
                .message(message)
                .build());
    }
}
