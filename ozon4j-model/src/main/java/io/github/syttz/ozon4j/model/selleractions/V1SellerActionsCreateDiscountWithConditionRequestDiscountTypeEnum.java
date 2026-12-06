package io.github.syttz.ozon4j.model.selleractions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 优惠类型:{@code PERCENT} 优惠率.
 */
public enum V1SellerActionsCreateDiscountWithConditionRequestDiscountTypeEnum {

    PERCENT("PERCENT");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1SellerActionsCreateDiscountWithConditionRequestDiscountTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1SellerActionsCreateDiscountWithConditionRequestDiscountTypeEnum fromValue(String value) {
        for (V1SellerActionsCreateDiscountWithConditionRequestDiscountTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
