package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 返回类型: - {@code UNSPECIFIED} 未显示; - {@code SUPPLY_RETURN} 从出货返回; - {@code STOCK_RETURN} 从流出返回.
 */
public enum Returnv1BoxGetByBarcodeResponseReturnTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    SUPPLY_RETURN("SUPPLY_RETURN"),
    STOCK_RETURN("STOCK_RETURN");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Returnv1BoxGetByBarcodeResponseReturnTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Returnv1BoxGetByBarcodeResponseReturnTypeEnum fromValue(String value) {
        for (Returnv1BoxGetByBarcodeResponseReturnTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
