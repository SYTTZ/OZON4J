package com.syt.ozon4j.core.http;

/**
 * HTTP 响应回调处理接口（对应 WxJava 的 {@code ResponseHandler}）。
 *
 * <p>用于"拿到响应后由调用方自己处理"的场景，例如流式写入文件、只统计条数不需要完整对象。
 * 与 WxJava 保持一致：极简的 {@code void handle(T t)}。</p>
 *
 * @param <T> 响应对象类型
 */
@FunctionalInterface
public interface ResponseHandler<T> {

    /** 处理响应对象。 */
    void handle(T t);
}
