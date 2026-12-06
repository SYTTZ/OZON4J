package io.github.syttz.ozon4j.model.cancellationapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 选取消申请的状态: - {@code ALL} 任何状态的申请, - {@code ON_APPROVAL} 正在审议的申请, - {@code APPROVED} 确认的申请, - {@code REJECTED} 被拒绝的申请.
 */
public enum V2CancellationStateEnumFilters {

    ALL("ALL"),
    ON_APPROVAL("ON_APPROVAL"),
    APPROVED("APPROVED"),
    REJECTED("REJECTED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V2CancellationStateEnumFilters(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V2CancellationStateEnumFilters fromValue(String value) {
        for (V2CancellationStateEnumFilters candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
