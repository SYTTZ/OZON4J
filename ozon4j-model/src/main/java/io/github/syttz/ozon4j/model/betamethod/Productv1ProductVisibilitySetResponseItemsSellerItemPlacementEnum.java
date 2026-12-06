package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 销售者所设定的可见性值: - {@code UNSPECIFIED} 未确定; - {@code OZON} 仅在Ozon上; - {@code SELECT} 仅在Select上; - {@code OZON_SELECT} 在Select和Ozon上; - {@code NONE} 货物隐藏在任何地方.
 */
public enum Productv1ProductVisibilitySetResponseItemsSellerItemPlacementEnum {

    UNSPECIFIED("UNSPECIFIED"),
    OZON("OZON"),
    SELECT("SELECT"),
    OZON_SELECT("OZON_SELECT"),
    NONE("NONE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Productv1ProductVisibilitySetResponseItemsSellerItemPlacementEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Productv1ProductVisibilitySetResponseItemsSellerItemPlacementEnum fromValue(String value) {
        for (Productv1ProductVisibilitySetResponseItemsSellerItemPlacementEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
