package io.github.syttz.ozon4j.core.http;

import io.github.syttz.ozon4j.core.error.OzonErrorException;

import java.io.IOException;

/**
 * {@link RequestExecutor} 的默认实现：把请求委托给 {@link OzonHttpClient}。
 *
 * <p>对应 WxJava 的 {@code SimplePostRequestExecutor.create(requestHttp)}：这里与实现类型无关，
 * 因为"用哪个 HTTP 库"已经由 {@link OzonHttpClient} 自己决定。</p>
 *
 * @param <T> 返回值类型
 * @param <E> 请求参数类型
 */
public final class DefaultRequestExecutor<T, E> implements RequestExecutor<T, E> {

    private final OzonHttpClient httpClient;
    private final Class<T> responseType;

    public DefaultRequestExecutor(OzonHttpClient httpClient, Class<T> responseType) {
        this.httpClient = httpClient;
        this.responseType = responseType;
    }

    @Override
    public T execute(String path, E data) throws OzonErrorException, IOException {
        return httpClient.post(path, data, responseType);
    }
}
