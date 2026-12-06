package io.github.syttz.ozon4j.model.cancellationapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 取消的发起人: - {@code SELLER} 卖家, - {@code CLIENT} 买家, - {@code OZON}  Ozon, - {@code SYSTEM} 系统, - {@code DELIVERY} 送货服务.
 */
public enum V2CancellationInitiatorEnum {

    OZON("OZON"),
    SELLER("SELLER"),
    CLIENT("CLIENT"),
    SYSTEM("SYSTEM"),
    DELIVERY("DELIVERY");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V2CancellationInitiatorEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V2CancellationInitiatorEnum fromValue(String value) {
        for (V2CancellationInitiatorEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
