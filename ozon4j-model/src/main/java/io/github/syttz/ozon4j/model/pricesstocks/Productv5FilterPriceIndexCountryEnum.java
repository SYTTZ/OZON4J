package io.github.syttz.ozon4j.model.pricesstocks;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 价格指数货币过器: - {@code RU} 卢布; - {@code KZ}  тенге.
 */
public enum Productv5FilterPriceIndexCountryEnum {

    RU("RU"),
    KZ("KZ");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Productv5FilterPriceIndexCountryEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Productv5FilterPriceIndexCountryEnum fromValue(String value) {
        for (Productv5FilterPriceIndexCountryEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
