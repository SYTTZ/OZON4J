package io.github.syttz.ozon4j.model.reviewapibeta;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 添加商品的状态: - {@code SUCCESS} 添加商品; - {@code FAILED} 错误.
 */
public enum Reviewv1ReviewFirstReviewsCollectionProductAddResponseStatusEnum {

    SUCCESS("SUCCESS"),
    FAILED("FAILED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Reviewv1ReviewFirstReviewsCollectionProductAddResponseStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Reviewv1ReviewFirstReviewsCollectionProductAddResponseStatusEnum fromValue(String value) {
        for (Reviewv1ReviewFirstReviewsCollectionProductAddResponseStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
