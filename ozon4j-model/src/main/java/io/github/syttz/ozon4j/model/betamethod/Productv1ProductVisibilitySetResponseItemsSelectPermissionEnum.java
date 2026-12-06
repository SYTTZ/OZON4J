package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 产品在Ozon 选择: - {@code UNSPECIFIED} 未确定; - {@code RESTRICTED} 产品不能出售; - {@code ALLOWED} 产品可以出售.
 */
public enum Productv1ProductVisibilitySetResponseItemsSelectPermissionEnum {

    UNSPECIFIED("UNSPECIFIED"),
    RESTRICTED("RESTRICTED"),
    ALLOWED("ALLOWED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Productv1ProductVisibilitySetResponseItemsSelectPermissionEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Productv1ProductVisibilitySetResponseItemsSelectPermissionEnum fromValue(String value) {
        for (Productv1ProductVisibilitySetResponseItemsSelectPermissionEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
