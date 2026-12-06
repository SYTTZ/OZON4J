package io.github.syttz.ozon4j.model.sellerinfo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 值类型: - {@code UNKNOWN} 未确定, - {@code INDEX} 指数, - {@code PERCENT} 百分比, - {@code TIME} 时间, - {@code RATIO} 系数, - {@code REVIEW_SCORE} 评价, - {@code COUNT} 账号.
 */
public enum SellerInfoResponseRatingTypeEnum {

    UNKNOWN("UNKNOWN"),
    INDEX("INDEX"),
    PERCENT("PERCENT"),
    TIME("TIME"),
    RATIO("RATIO"),
    REVIEW_SCORE("REVIEW_SCORE"),
    COUNT("COUNT");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    SellerInfoResponseRatingTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static SellerInfoResponseRatingTypeEnum fromValue(String value) {
        for (SellerInfoResponseRatingTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
