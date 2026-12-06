package io.github.syttz.ozon4j.core.impl;

import io.github.syttz.ozon4j.core.error.OzonErrorException;
import io.github.syttz.ozon4j.core.result.OzonError;

/**
 * 生成代码用到的辅助方法（保持生成文件短小，避免把逻辑写进模板）。
 *
 * <p>不建议业务代码直接调用。</p>
 */
public final class OzonClientImplSupport {

    private OzonClientImplSupport() {
    }

    /**
     * 文档里声明了、但当前 SDK 无法正确调用的接口（例如请求体是 multipart/form-data，
     * 或者 requestBody 引用了响应类型）。抛出明确的异常而不是静默失败。
     */
    public static <T> T unsupported(String operation) throws OzonErrorException {
        throw new OzonErrorException(OzonError.builder()
                .httpStatus(0)
                .code(-1)
                .message("该接口暂不支持直接调用：" + operation + "，请使用 OzonClient.post/postRaw 通用兜底")
                .build());
    }
}
