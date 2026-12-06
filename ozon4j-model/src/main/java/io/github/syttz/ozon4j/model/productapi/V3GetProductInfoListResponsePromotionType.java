package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 股票类型: - {@code UNSPECIFIED} 未确定; - {@code REVIEWS_PROMO} 股票 快速收集反.
 */
public enum V3GetProductInfoListResponsePromotionType {

    UNSPECIFIED("UNSPECIFIED"),
    REVIEWS_PROMO("REVIEWS_PROMO");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V3GetProductInfoListResponsePromotionType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V3GetProductInfoListResponsePromotionType fromValue(String value) {
        for (V3GetProductInfoListResponsePromotionType candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
