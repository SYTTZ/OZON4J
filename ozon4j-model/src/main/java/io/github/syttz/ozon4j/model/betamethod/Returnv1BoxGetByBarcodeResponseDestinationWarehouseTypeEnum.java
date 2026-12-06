package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 库类型: - {@code UNSPECIFIED} 未表示; - {@code SELLER_WAREHOUSE} 卖家的库; - {@code OZON_WAREHOUSE}  Ozon 库.
 */
public enum Returnv1BoxGetByBarcodeResponseDestinationWarehouseTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    SELLER_WAREHOUSE("SELLER_WAREHOUSE"),
    OZON_WAREHOUSE("OZON_WAREHOUSE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Returnv1BoxGetByBarcodeResponseDestinationWarehouseTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Returnv1BoxGetByBarcodeResponseDestinationWarehouseTypeEnum fromValue(String value) {
        for (Returnv1BoxGetByBarcodeResponseDestinationWarehouseTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
