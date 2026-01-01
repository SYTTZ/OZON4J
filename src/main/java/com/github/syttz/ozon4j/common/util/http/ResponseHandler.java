package com.github.syttz.ozon4j.common.util.http;

/**
 * http请求响应回调处理接口.
 *
 * @param <T> 返回值类型
 * @author chenzj
 */
public interface ResponseHandler<T> {
  /**
   * 响应结果处理.
   *
   * @param t 要处理的对象
   */
  void handle(T t);
}
