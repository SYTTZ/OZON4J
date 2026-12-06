package io.github.syttz.ozon4j.model.supplyorder;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 操作状态: - {@code SUCCESS}  协议协议; - {@code IN_PROGRESS}  程序中的协议; - {@code FAILED}  协议协议时的错误.
 */
public enum Supplyorderv1SupplyOrderActAcceptStatusResponseStatusEnum {

    SUCCESS("SUCCESS"),
    IN_PROGRESS("IN_PROGRESS"),
    FAILED("FAILED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Supplyorderv1SupplyOrderActAcceptStatusResponseStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Supplyorderv1SupplyOrderActAcceptStatusResponseStatusEnum fromValue(String value) {
        for (Supplyorderv1SupplyOrderActAcceptStatusResponseStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
