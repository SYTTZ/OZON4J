package io.github.syttz.ozon4j.model.orderapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 交付类型: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式: - 快递方式
 */
public enum DeliveryTypeEnum {

    COURIER("COURIER"),
    PVZ("PVZ"),
    POSTAMAT("POSTAMAT");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    DeliveryTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DeliveryTypeEnum fromValue(String value) {
        for (DeliveryTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
