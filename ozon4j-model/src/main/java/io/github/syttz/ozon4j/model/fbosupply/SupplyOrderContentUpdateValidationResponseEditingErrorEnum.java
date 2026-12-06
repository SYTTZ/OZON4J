package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum SupplyOrderContentUpdateValidationResponseEditingErrorEnum {

    UNSPECIFIED("UNSPECIFIED"),
    UNKNOWN("UNKNOWN"),
    INCORRECT_SUPPLY_STATE("INCORRECT_SUPPLY_STATE"),
    DEADLINE("DEADLINE"),
    UTD_IS_UPLOADED("UTD_IS_UPLOADED"),
    STORAGE_WAREHOUSE_IS_NOT_WMS("STORAGE_WAREHOUSE_IS_NOT_WMS"),
    CONTRACT_IS_NOT_VALID_FOR_HANDLING_ORDERS("CONTRACT_IS_NOT_VALID_FOR_HANDLING_ORDERS"),
    SUPPLY_IS_VIRTUAL("SUPPLY_IS_VIRTUAL"),
    SUPPLY_DOES_NOT_BELONG_TO_COMPANY("SUPPLY_DOES_NOT_BELONG_TO_COMPANY"),
    ASSORTMENT_REJECTION_REASON_CORRUPTED_ASSORTMENT("ASSORTMENT_REJECTION_REASON_CORRUPTED_ASSORTMENT"),
    ASSORTMENT_REJECTION_REASON_STORAGE_BELARUS_SKU_HAS_NO_ANY_FEACN("ASSORTMENT_REJECTION_REASON_STORAGE_BELARUS_SKU_HAS_NO_ANY_FEACN"),
    ASSORTMENT_REJECTION_REASON_STORAGE_BELARUS_SKU_HAS_NO_SELLER_FEACN("ASSORTMENT_REJECTION_REASON_STORAGE_BELARUS_SKU_HAS_NO_SELLER_FEACN"),
    ASSORTMENT_REJECTION_REASON_TRACEABLE_SKU_HAS_NO_GTIN_BARCODE("ASSORTMENT_REJECTION_REASON_TRACEABLE_SKU_HAS_NO_GTIN_BARCODE"),
    ASSORTMENT_REJECTION_REASON_TRACEABLE_SKU_HAS_NO_MEASUREMENT_UNIT_QUANTITY("ASSORTMENT_REJECTION_REASON_TRACEABLE_SKU_HAS_NO_MEASUREMENT_UNIT_QUANTITY");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    SupplyOrderContentUpdateValidationResponseEditingErrorEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static SupplyOrderContentUpdateValidationResponseEditingErrorEnum fromValue(String value) {
        for (SupplyOrderContentUpdateValidationResponseEditingErrorEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
