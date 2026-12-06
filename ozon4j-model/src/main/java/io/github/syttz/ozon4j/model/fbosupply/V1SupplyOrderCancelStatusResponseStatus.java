package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 取消申请的状态. 可能的含义: - {@code SUCCESS} 申请取消. - {@code IN_PROGRESS} 申请在取消过程中. - {@code ERROR} 错误.
 */
public enum V1SupplyOrderCancelStatusResponseStatus {

    SUCCESS("SUCCESS"),
    IN_PROGRESS("IN_PROGRESS"),
    ERROR("ERROR");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1SupplyOrderCancelStatusResponseStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1SupplyOrderCancelStatusResponseStatus fromValue(String value) {
        for (V1SupplyOrderCancelStatusResponseStatus candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
