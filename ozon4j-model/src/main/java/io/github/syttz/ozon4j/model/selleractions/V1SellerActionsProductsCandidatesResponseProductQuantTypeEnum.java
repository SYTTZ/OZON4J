package io.github.syttz.ozon4j.model.selleractions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 量子型: - {@code UNSPECIFIED} 未确定, - {@code BOX} 盒子, - {@code PALLET} 货物.
 */
public enum V1SellerActionsProductsCandidatesResponseProductQuantTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    BOX("BOX"),
    PALLET("PALLET"),
    GENERAL("GENERAL");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1SellerActionsProductsCandidatesResponseProductQuantTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1SellerActionsProductsCandidatesResponseProductQuantTypeEnum fromValue(String value) {
        for (V1SellerActionsProductsCandidatesResponseProductQuantTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
