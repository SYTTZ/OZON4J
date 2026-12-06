package io.github.syttz.ozon4j.model.draftdirect;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 错误代码: - {@code CODE_UNSPECIFIED} 未确定; - {@code NO_RESPONSE_FROM_3PF} 申请取消未确认,我们没有得到来自合作伙伴的库的回复; - {@code ACCEPTANCE_ALREADY_STARTED} 申请取消未确认,收取已经开始.
 */
public enum CancellationErrorCode {

    CODE_UNSPECIFIED("CODE_UNSPECIFIED"),
    NO_RESPONSE_FROM_3PF("NO_RESPONSE_FROM_3PF"),
    ACCEPTANCE_ALREADY_STARTED("ACCEPTANCE_ALREADY_STARTED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    CancellationErrorCode(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static CancellationErrorCode fromValue(String value) {
        for (CancellationErrorCode candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
