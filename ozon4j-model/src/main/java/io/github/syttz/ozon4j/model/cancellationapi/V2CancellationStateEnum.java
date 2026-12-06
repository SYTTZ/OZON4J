package io.github.syttz.ozon4j.model.cancellationapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 申请状态: - {@code ON_APPROVAL} 申请正在审理, - {@code APPROVED} 确认的申请, - {@code REJECTED} 拒绝的申请.
 */
public enum V2CancellationStateEnum {

    ON_APPROVAL("ON_APPROVAL"),
    APPROVED("APPROVED"),
    REJECTED("REJECTED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V2CancellationStateEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V2CancellationStateEnum fromValue(String value) {
        for (V2CancellationStateEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
