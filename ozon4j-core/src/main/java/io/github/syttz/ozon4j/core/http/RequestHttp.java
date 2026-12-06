package io.github.syttz.ozon4j.core.http;

/**
 * 提供底层 HTTP 客户端与代理（对应 WxJava 的 {@code RequestHttp<H, P>}）。
 *
 * <p>WxJava 用泛型 {@code H}（客户端类型）、{@code P}（代理类型）让每种实现各自暴露自己的客户端对象。
 * ozon4j 保持一致：{@code JoddOzonHttpClient} 返回 {@code HttpRequest}，
 * {@code OkHttpOzonHttpClient} 返回 {@code OkHttpClient}，调用方可以取出来做额外配置。</p>
 *
 * @param <H> HTTP 客户端类型
 * @param <P> 代理类型
 */
public interface RequestHttp<H, P> {

    /** 返回底层 HTTP 客户端。 */
    H getRequestHttpClient();

    /** 返回代理配置；该实现不支持代理时返回 null。 */
    P getRequestHttpProxy();

    /** 返回实现类型。 */
    HttpClientKind getRequestType();
}
