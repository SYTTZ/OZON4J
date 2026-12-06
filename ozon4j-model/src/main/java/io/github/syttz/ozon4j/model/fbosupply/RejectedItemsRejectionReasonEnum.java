package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum RejectedItemsRejectionReasonEnum {

    UNSPECIFIED("UNSPECIFIED"),
    UNKNOWN("UNKNOWN"),
    OUT_OF_ASSORTMENT("OUT_OF_ASSORTMENT"),
    INVALID("INVALID"),
    INCOMPATIBLE_WAREHOUSE("INCOMPATIBLE_WAREHOUSE"),
    EMPTY_BARCODE("EMPTY_BARCODE"),
    EMPTY_PS_ATTRIBUTE("EMPTY_PS_ATTRIBUTE"),
    MULTIPLICITY("MULTIPLICITY"),
    NO_PRICE("NO_PRICE"),
    INVALID_ITEM_COUNT_MAX("INVALID_ITEM_COUNT_MAX"),
    INVALID_ITEM_COUNT_ZERO("INVALID_ITEM_COUNT_ZERO"),
    INCOMPATIBLE_SHIPMENT_TYPE("INCOMPATIBLE_SHIPMENT_TYPE"),
    ECONOM_QUANT_IS_NOT_FROZEN("ECONOM_QUANT_IS_NOT_FROZEN"),
    QUANTITY_NOT_MULTIPLE_BY_QUANT("QUANTITY_NOT_MULTIPLE_BY_QUANT"),
    INVALID_QUANT_VALUE("INVALID_QUANT_VALUE"),
    JEWELRY_FORBIDDEN_FOR_ECONOM("JEWELRY_FORBIDDEN_FOR_ECONOM"),
    NON_UNIQUE_ECONOM_ITEM_IN_REQUEST("NON_UNIQUE_ECONOM_ITEM_IN_REQUEST"),
    NON_UNIQUE_ECONOM_ITEM_IN_DESTINATION_BUNDLE("NON_UNIQUE_ECONOM_ITEM_IN_DESTINATION_BUNDLE"),
    SKU_REJECTED_BY_ACCEPTANCE_RESTRICTIONS("SKU_REJECTED_BY_ACCEPTANCE_RESTRICTIONS"),
    SKU_WITH_ETTN_REQUIRED_TAG_NOT_ALLOWED("SKU_WITH_ETTN_REQUIRED_TAG_NOT_ALLOWED"),
    SKU_WITHOUT_ETTN_REQUIRED_TAG_NOT_ALLOWED("SKU_WITHOUT_ETTN_REQUIRED_TAG_NOT_ALLOWED"),
    SKU_WITH_TRACEABLE_TAG_NOT_ALLOWED("SKU_WITH_TRACEABLE_TAG_NOT_ALLOWED"),
    EMPTY_CLUSTER("EMPTY_CLUSTER"),
    SKU_IS_RESTRICTED("SKU_IS_RESTRICTED"),
    SKU_WITH_UTD_REQUIRED_TAG_NOT_ALLOWED("SKU_WITH_UTD_REQUIRED_TAG_NOT_ALLOWED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    RejectedItemsRejectionReasonEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static RejectedItemsRejectionReasonEnum fromValue(String value) {
        for (RejectedItemsRejectionReasonEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
