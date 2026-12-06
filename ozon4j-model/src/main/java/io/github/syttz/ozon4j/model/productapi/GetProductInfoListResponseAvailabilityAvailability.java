package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 商品可用性: - {@code HIDDEN} 隐藏; - {@code AVAILABLE} 可用; - {@code UNAVAILABLE} 不可用, SKU已删除.
 */
public enum GetProductInfoListResponseAvailabilityAvailability {

    HIDDEN("HIDDEN"),
    AVAILABLE("AVAILABLE"),
    UNAVAILABLE("UNAVAILABLE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    GetProductInfoListResponseAvailabilityAvailability(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static GetProductInfoListResponseAvailabilityAvailability fromValue(String value) {
        for (GetProductInfoListResponseAvailabilityAvailability candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
