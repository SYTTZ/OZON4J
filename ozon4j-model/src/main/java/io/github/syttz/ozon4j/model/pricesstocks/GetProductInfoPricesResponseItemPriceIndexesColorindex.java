package io.github.syttz.ozon4j.model.pricesstocks;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 商品价格总结指数: - {@code WITHOUT_INDEX} 没有指数, - {@code SUPER} 超级有利可图, - {@code GREEN} 有利可图, - {@code YELLOW} 适度, - {@code RED} 不有利可图.
 */
public enum GetProductInfoPricesResponseItemPriceIndexesColorindex {

    WITHOUT_INDEX("WITHOUT_INDEX"),
    GREEN("GREEN"),
    YELLOW("YELLOW"),
    RED("RED"),
    SUPER("SUPER");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    GetProductInfoPricesResponseItemPriceIndexesColorindex(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static GetProductInfoPricesResponseItemPriceIndexesColorindex fromValue(String value) {
        for (GetProductInfoPricesResponseItemPriceIndexesColorindex candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
