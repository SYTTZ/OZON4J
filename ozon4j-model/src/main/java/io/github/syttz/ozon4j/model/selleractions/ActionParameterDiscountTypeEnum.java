package io.github.syttz.ozon4j.model.selleractions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 折扣类型: - {@code UNSPECIFIED} 未确定; - {@code RUB} 卢布折扣; - {@code PERCENT} 利息折扣; - {@code FINAL_PRICE} 最终价格; - {@code INSTALLED_PERIOD} 分期期; - {@code CURRENCY} 货币折扣.
 */
public enum ActionParameterDiscountTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    RUB("RUB"),
    PERCENT("PERCENT"),
    FINAL_PRICE("FINAL_PRICE"),
    INSTALLED_PERIOD("INSTALLED_PERIOD"),
    CURRENCY("CURRENCY");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ActionParameterDiscountTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ActionParameterDiscountTypeEnum fromValue(String value) {
        for (ActionParameterDiscountTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
