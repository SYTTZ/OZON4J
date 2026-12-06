package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 产品放置区: - {@code UNSPECIFIED} 未表示; - {@code CLOSED_ZONE} 封闭区; - {@code DANGEROUS_GOODS} 危险类24的商品; - {@code PRODUCTS} 产品; - {@code SORT} 分类的商品; - {@code NON_SORT} 未分类的商品; - {@code OVERSIZE} 大型产品; - {@code JEWELRY} 珠宝产品; - {@code UNRESOLVED} 未知区.
 */
public enum V1ItemResponsePlacementzone {

    UNSPECIFIED("UNSPECIFIED"),
    CLOSED_ZONE("CLOSED_ZONE"),
    DANGEROUS_GOODS("DANGEROUS_GOODS"),
    PRODUCTS("PRODUCTS"),
    SORT("SORT"),
    NON_SORT("NON_SORT"),
    OVERSIZE("OVERSIZE"),
    JEWELRY("JEWELRY"),
    UNRESOLVED("UNRESOLVED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1ItemResponsePlacementzone(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1ItemResponsePlacementzone fromValue(String value) {
        for (V1ItemResponsePlacementzone candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
