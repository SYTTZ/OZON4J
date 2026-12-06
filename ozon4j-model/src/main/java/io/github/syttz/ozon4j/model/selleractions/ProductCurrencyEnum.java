package io.github.syttz.ozon4j.model.selleractions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 货币: - {@code RUB} 俄罗斯卢布; - {@code BYN} 白俄罗斯卢布; - {@code KZT}
 */
public enum ProductCurrencyEnum {

    RUB("RUB"),
    BYN("BYN"),
    KZT("KZT"),
    EUR("EUR"),
    USD("USD"),
    CNY("CNY");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ProductCurrencyEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ProductCurrencyEnum fromValue(String value) {
        for (ProductCurrencyEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
