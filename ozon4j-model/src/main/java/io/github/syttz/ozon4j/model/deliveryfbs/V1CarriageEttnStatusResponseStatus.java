package io.github.syttz.ozon4j.model.deliveryfbs;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 在可追踪的发货中电子TTN检查状态: - {@code NOT_UPLOADED} 未加载; - {@code PROCESSING} 在检查过程中; - {@code SUCCESS} 已检查; - {@code FAILED} 错误.
 */
public enum V1CarriageEttnStatusResponseStatus {

    NOT_UPLOADED("NOT_UPLOADED"),
    PROCESSING("PROCESSING"),
    SUCCESS("SUCCESS"),
    FAILED("FAILED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1CarriageEttnStatusResponseStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1CarriageEttnStatusResponseStatus fromValue(String value) {
        for (V1CarriageEttnStatusResponseStatus candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
