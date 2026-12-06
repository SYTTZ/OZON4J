package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 数据状态: - {@code UNSPECIFIED} 未显示; - {@code ERROR} 错误; - {@code IN_PROGRESS} 设置; - {@code SUCCESS} 设置.
 */
public enum V1GetSupplyOrderTimeslotStatusResponseStatus {

    STATUS_UNSPECIFIED("STATUS_UNSPECIFIED"),
    STATUS_ERROR("STATUS_ERROR"),
    STATUS_IN_PROGRESS("STATUS_IN_PROGRESS"),
    STATUS_SUCCESS("STATUS_SUCCESS");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1GetSupplyOrderTimeslotStatusResponseStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1GetSupplyOrderTimeslotStatusResponseStatus fromValue(String value) {
        for (V1GetSupplyOrderTimeslotStatusResponseStatus candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
