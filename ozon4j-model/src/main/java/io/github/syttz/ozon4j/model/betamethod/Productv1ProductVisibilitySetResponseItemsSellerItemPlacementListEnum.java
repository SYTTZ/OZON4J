package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Productv1ProductVisibilitySetResponseItemsSellerItemPlacementListEnum {

    UNSPECIFIED("UNSPECIFIED"),
    OZON("OZON"),
    SELECT("SELECT");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Productv1ProductVisibilitySetResponseItemsSellerItemPlacementListEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Productv1ProductVisibilitySetResponseItemsSellerItemPlacementListEnum fromValue(String value) {
        for (Productv1ProductVisibilitySetResponseItemsSellerItemPlacementListEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
