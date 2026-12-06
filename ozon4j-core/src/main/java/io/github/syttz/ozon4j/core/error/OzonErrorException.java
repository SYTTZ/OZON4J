package io.github.syttz.ozon4j.core.error;

import io.github.syttz.ozon4j.core.result.OzonError;

/**
 * Ozon 调用失败时抛出的受检异常（对齐 WxJava 的 {@code WxErrorException}）。
 *
 * <p>设计：异常本身只承担“传递”，真正可编程判断的信息都在 {@link #getError()} 里，
 * 与 WxJava {@code WxErrorException.getError()} 返回 {@code WxError} 同构。</p>
 *
 * <pre>
 * try {
 *     V1SellerInfoResponse resp = client.sellerInfoApi().sellerInfo();
 * } catch (OzonErrorException e) {
 *     OzonError error = e.getError();
 *     if (error.getCode() == 8) {   // RESOURCE_EXHAUSTED
 *         // 限流，稍后重试
 *     }
 * }
 * </pre>
 */
public class OzonErrorException extends Exception {

    private static final long serialVersionUID = 1L;

    /** 网络错误等没有业务错误体时使用的错误码。 */
    public static final int NO_ERROR_CODE = -1;

    private final transient OzonError error;

    /** 只有一段描述、没有结构化错误体时使用（对应 WxJava 的 {@code WxErrorException(String message)}）。 */
    public OzonErrorException(String message) {
        this(OzonError.builder().httpStatus(0).code(NO_ERROR_CODE).message(message).build());
    }

    public OzonErrorException(OzonError error) {
        super(error == null ? "unknown Ozon error" : error.toString());
        this.error = error;
    }

    public OzonErrorException(OzonError error, Throwable cause) {
        super(error == null ? "unknown Ozon error" : error.toString(), cause);
        this.error = error;
    }

    /** 网络层错误（连接失败、超时、响应体非法）。 */
    public OzonErrorException(Throwable cause) {
        this(OzonError.transport(cause), cause);
    }

    public OzonError getError() {
        return error;
    }

    /** HTTP 状态码；网络错误时为 0。 */
    public int getHttpStatus() {
        return error == null ? 0 : error.getHttpStatus();
    }

    /** Ozon 业务错误码；未知时为 {@value #NO_ERROR_CODE}。 */
    public int getCode() {
        return error == null ? NO_ERROR_CODE : error.getCode();
    }

    /** 是否为网络/传输层错误。 */
    public boolean isTransportError() {
        return error != null && error.isTransportError();
    }
}
