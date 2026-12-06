package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 在哪些窗口上显示货物: - {@code UNSPECIFIED} 未确定; - {@code OZON} 仅为Ozon; - {@code SELECT} 仅为Select; - {@code OZON_SELECT} 仅为Select和Ozon; - {@code NONE} 货物隐藏在任何地方.
 */
public enum Productv1ProductVisibilitySetResponseItemsShowcasesVisibilityEnum {

    UNSPECIFIED("UNSPECIFIED"),
    OZON("OZON"),
    SELECT("SELECT"),
    OZON_SELECT("OZON_SELECT"),
    NONE("NONE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Productv1ProductVisibilitySetResponseItemsShowcasesVisibilityEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Productv1ProductVisibilitySetResponseItemsShowcasesVisibilityEnum fromValue(String value) {
        for (Productv1ProductVisibilitySetResponseItemsShowcasesVisibilityEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
