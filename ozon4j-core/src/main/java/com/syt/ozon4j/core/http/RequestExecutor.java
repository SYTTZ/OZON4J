package com.syt.ozon4j.core.http;

import com.syt.ozon4j.core.error.OzonErrorException;

import java.io.IOException;

/**
 * 单次 HTTP 请求的执行器（对应 WxJava 的 {@code RequestExecutor<T, E>}）。
 *
 * <p>WxJava 里每种 HTTP 实现各有一套执行器，由 {@code SimplePostRequestExecutor.create(requestHttp)}
 * 按 {@code getRequestType()} 选择。ozon4j 保持同一结构，但把"执行细节"收敛到
 * {@link AbstractOzonHttpClient#send}，所以这里只需要一个通用实现
 * {@link DefaultRequestExecutor}，避免为 5 种实现各写一遍重复逻辑。</p>
 *
 * @param <T> 返回值类型
 * @param <E> 请求参数类型
 */
public interface RequestExecutor<T, E> {

    /**
     * 执行请求并返回解析结果。
     *
     * @param path 接口路径，例如 {@code /v1/seller/info}
     * @param data 请求体；无请求体传 null
     * @return 解析后的响应对象
     * @throws OzonErrorException 业务错误或网络错误
     * @throws IOException        底层 IO 异常（多数实现会包装成 OzonErrorException）
     */
    T execute(String path, E data) throws OzonErrorException, IOException;

    /**
     * 执行请求，解析后通过 {@link ResponseHandler} 回调处理。
     */
    default void execute(String path, E data, ResponseHandler<T> handler) throws OzonErrorException, IOException {
        handler.handle(execute(path, data));
    }
}
