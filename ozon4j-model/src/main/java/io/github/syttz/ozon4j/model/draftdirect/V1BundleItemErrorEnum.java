package io.github.syttz.ozon4j.model.draftdirect;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum V1BundleItemErrorEnum {

    BUNDLE_ITEM_ERROR_UNSPECIFIED("BUNDLE_ITEM_ERROR_UNSPECIFIED"),
    OUT_OF_ASSORTMENT("OUT_OF_ASSORTMENT"),
    INVALID("INVALID"),
    INCOMPATIBLE_WAREHOUSE("INCOMPATIBLE_WAREHOUSE"),
    INVALID_BARCODE("INVALID_BARCODE"),
    MULTIPLICITY("MULTIPLICITY"),
    NO_PRICE("NO_PRICE"),
    BANNED("BANNED"),
    DUPLICATE_ITEMS("DUPLICATE_ITEMS"),
    ZERO_QUANTITY("ZERO_QUANTITY"),
    QUANTITY_GREATER_THEN_MAX("QUANTITY_GREATER_THEN_MAX"),
    NO_SALES("NO_SALES"),
    SURPLUS("SURPLUS"),
    AVAILABILITY_IS_EMPTY("AVAILABILITY_IS_EMPTY");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1BundleItemErrorEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1BundleItemErrorEnum fromValue(String value) {
        for (V1BundleItemErrorEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
