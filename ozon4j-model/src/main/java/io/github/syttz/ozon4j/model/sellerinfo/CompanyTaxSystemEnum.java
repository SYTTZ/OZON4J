package io.github.syttz.ozon4j.model.sellerinfo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 税收系统: - {@code UNKNOWN} 未知, - {@code UNSPECIFIED} 未确定, - {@code OSNO}
 */
public enum CompanyTaxSystemEnum {

    UNKNOWN("UNKNOWN"),
    UNSPECIFIED("UNSPECIFIED"),
    OSNO("OSNO"),
    USN("USN"),
    NPD("NPD"),
    AUSN("AUSN"),
    PSN("PSN");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    CompanyTaxSystemEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static CompanyTaxSystemEnum fromValue(String value) {
        for (CompanyTaxSystemEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
