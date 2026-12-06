package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 价格指数的类型: - {@code COLOR_INDEX_UNSPECIFIED} 未确定, - {@code COLOR_INDEX_WITHOUT_INDEX} 没有, - {@code COLOR_INDEX_SUPER} 超级有利可图, - {@code COLOR_INDEX_GREEN} 有利可图, - {@code COLOR_INDEX_YELLOW} 适度, - {@code COLOR_INDEX_RED} 不有利可图.
 */
public enum PriceIndexesColorIndex {

    COLOR_INDEX_UNSPECIFIED("COLOR_INDEX_UNSPECIFIED"),
    COLOR_INDEX_WITHOUT_INDEX("COLOR_INDEX_WITHOUT_INDEX"),
    COLOR_INDEX_SUPER("COLOR_INDEX_SUPER"),
    COLOR_INDEX_GREEN("COLOR_INDEX_GREEN"),
    COLOR_INDEX_YELLOW("COLOR_INDEX_YELLOW"),
    COLOR_INDEX_RED("COLOR_INDEX_RED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    PriceIndexesColorIndex(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static PriceIndexesColorIndex fromValue(String value) {
        for (PriceIndexesColorIndex candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
