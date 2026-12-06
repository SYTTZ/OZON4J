package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 盒类型: - {@code UNSPECIFIED} 未显示; - {@code SUPPLY_SURPLUS} 余额; - {@code SUPPLY_DEFECT} 结婚; - {@code STOCK} 余额.
 */
public enum Returnv1BoxGetByBarcodeResponseTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    SUPPLY_SURPLUS("SUPPLY_SURPLUS"),
    SUPPLY_DEFECT("SUPPLY_DEFECT"),
    STOCK("STOCK");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Returnv1BoxGetByBarcodeResponseTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Returnv1BoxGetByBarcodeResponseTypeEnum fromValue(String value) {
        for (Returnv1BoxGetByBarcodeResponseTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
