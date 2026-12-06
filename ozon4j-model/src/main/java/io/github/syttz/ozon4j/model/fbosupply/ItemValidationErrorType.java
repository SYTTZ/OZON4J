package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 错误类型: - {@code SUPPLY_ITEM_NOT_FOUND} 商品未找到; - {@code DUPLICATED_SUPPLY_ITEM} 商品复制件已找到; - {@code BEFORE_DEADLINE} 不准确的使用期限; - {@code SAME_BARCODES} 不同 SKU 具有相同的条纹码; - {@code SAME_ARTICLES} 不同 SKU 具有相同的条纹; - {@code NOT_UNIQUE_SKU_BY_PRODUCT} 货物装卸场中相同的 SKU 用于不同货物; - {@code QUANTITY_NOT_DIVISIBLE_BY_QUANT} 货物装卸场中 SKU 数量不乘以量子; - {@code NOT_SINGLE_PALLET_SKU_IN_PALLET_CARGO} 在货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物
 */
public enum ItemValidationErrorType {

    SUPPLY_ITEM_NOT_FOUND("SUPPLY_ITEM_NOT_FOUND"),
    DUPLICATED_SUPPLY_ITEM("DUPLICATED_SUPPLY_ITEM"),
    BEFORE_DEADLINE("BEFORE_DEADLINE"),
    SAME_BARCODES("SAME_BARCODES"),
    SAME_ARTICLES("SAME_ARTICLES"),
    NOT_UNIQUE_SKU_BY_PRODUCT("NOT_UNIQUE_SKU_BY_PRODUCT"),
    QUANTITY_NOT_DIVISIBLE_BY_QUANT("QUANTITY_NOT_DIVISIBLE_BY_QUANT"),
    NOT_SINGLE_PALLET_SKU_IN_PALLET_CARGO("NOT_SINGLE_PALLET_SKU_IN_PALLET_CARGO"),
    NOT_ONE_QUANT_PALLET_SKU("NOT_ONE_QUANT_PALLET_SKU"),
    NOT_ECONOM_SKU("NOT_ECONOM_SKU"),
    QUANTITY_LESS_ONE("QUANTITY_LESS_ONE"),
    SUPPLY_ITEM_WITH_QUANT_NOT_FOUND("SUPPLY_ITEM_WITH_QUANT_NOT_FOUND");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ItemValidationErrorType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ItemValidationErrorType fromValue(String value) {
        for (ItemValidationErrorType candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
