package com.github.syttz.ozon4j.common.util.http;

import java.io.IOException;

/**
 * http请求执行器.
 *
 * @param <Res> 返回值类型
 * @param <Req> 请求参数类型
 * @author chenzj
 */
public interface RequestExecutor<Res, Req> {

  /**
   * 执行http请求.
   *
   * @param uri    uri
   * @param data   数据
   * @return 响应结果
   * @throws OzonErrorException 自定义异常
   * @throws IOException      io异常
   */
  Res execute(String uri, Req data) throws OzonErrorException, IOException;

  /**
   * 执行http请求.
   *
   * @param uri     uri
   * @param data    数据
   * @param handler http响应处理器
   * @throws OzonErrorException 自定义异常
   * @throws IOException      io异常
   */
  void execute(String uri, Req data, ResponseHandler<Res> handler) throws OzonErrorException, IOException;


}
