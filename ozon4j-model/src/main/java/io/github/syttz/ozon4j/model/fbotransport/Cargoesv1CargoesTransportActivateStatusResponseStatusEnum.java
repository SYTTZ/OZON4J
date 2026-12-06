package io.github.syttz.ozon4j.model.fbotransport;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 交通运输货物位置的启动或关闭状态: - {@code SUCCESS} 成功; - {@code IN_PROGRESS} 在过程中; - {@code FAILED} 错误.
 */
public enum Cargoesv1CargoesTransportActivateStatusResponseStatusEnum {

    SUCCESS("SUCCESS"),
    IN_PROGRESS("IN_PROGRESS"),
    FAILED("FAILED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Cargoesv1CargoesTransportActivateStatusResponseStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Cargoesv1CargoesTransportActivateStatusResponseStatusEnum fromValue(String value) {
        for (Cargoesv1CargoesTransportActivateStatusResponseStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
