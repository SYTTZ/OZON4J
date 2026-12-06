package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ErrorErrorReasonEnum {

    UNSPECIFIED("UNSPECIFIED"),
    ORDER_CREATION_NOT_AVAILABLE_FOR_SELLER("ORDER_CREATION_NOT_AVAILABLE_FOR_SELLER"),
    ALL_ITEMS_REJECTED("ALL_ITEMS_REJECTED"),
    NOT_AVAILABLE_CLUSTERS("NOT_AVAILABLE_CLUSTERS"),
    ALL_ITEMS_COUNT_INVALID("ALL_ITEMS_COUNT_INVALID"),
    ALL_ITEMS_VOLUME_INVALID("ALL_ITEMS_VOLUME_INVALID"),
    ALL_BUNDLES_EMPTY("ALL_BUNDLES_EMPTY"),
    HAS_EMPTY_BUNDLE("HAS_EMPTY_BUNDLE"),
    DISABLED_FOR_SELLER("DISABLED_FOR_SELLER"),
    NO_ACTIVE_SELLER_WAREHOUSE("NO_ACTIVE_SELLER_WAREHOUSE"),
    INVALID_SELLER_WAREHOUSE("INVALID_SELLER_WAREHOUSE"),
    UNDEFINED("UNDEFINED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ErrorErrorReasonEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ErrorErrorReasonEnum fromValue(String value) {
        for (ErrorErrorReasonEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
