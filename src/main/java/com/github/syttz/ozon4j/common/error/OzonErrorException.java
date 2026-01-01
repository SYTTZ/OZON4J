package com.github.syttz.ozon4j.common.error;

/**
 * Ozon API异常类
 * @author chenzj
 */
public class OzonErrorException extends Exception {
    private static final long serialVersionUID = 1L;

    private final OzonError error;

    /**
     * 默认错误代码（用于非Ozon API错误）
     */
    private static final int DEFAULT_ERROR_CODE = -99;

    /**
     * 通过错误消息创建异常
     */
    public OzonErrorException(String message) {
        this(OzonError.builder().code(DEFAULT_ERROR_CODE).message(message).build());
    }

    /**
     * 通过OzonError对象创建异常
     */
    public OzonErrorException(OzonError error) {
        super(error.toString());
        this.error = error;
    }

    /**
     * 通过OzonError和根本原因创建异常
     */
    public OzonErrorException(OzonError error, Throwable cause) {
        super(error.toString(), cause);
        this.error = error;
    }

    /**
     * 通过根本异常创建OzonErrorException
     */
    public OzonErrorException(Throwable cause) {
        super(cause.getMessage(), cause);
        this.error = OzonError.builder()
            .code(DEFAULT_ERROR_CODE)
            .message(cause.getMessage())
            .build();
    }

    /**
     * 通过错误代码和消息快速创建异常
     */
    public OzonErrorException(int code, String message) {
        this(OzonError.builder().code(code).message(message).build());
    }

    /**
     * 从JSON响应创建异常
     */
    public static OzonErrorException fromJson(String json) {
        OzonError error = OzonError.fromJson(json);
        return new OzonErrorException(error);
    }

    public OzonError getError() {
        return this.error;
    }

    /**
     * 便捷方法：获取错误代码
     */
    public int getErrorCode() {
        return error != null ? error.getCode() : DEFAULT_ERROR_CODE;
    }

    /**
     * 便捷方法：获取错误消息
     */
    public String getErrorMessage() {
        return error != null ? error.getMessage() : getMessage();
    }
}