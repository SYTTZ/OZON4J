package io.github.syttz.ozon4j.model.reviewapibeta;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 评价目标的变化状态: - {@code SUCCESS} 评价目标已改变; - {@code FAILED} 错误.
 */
public enum Reviewv1ReviewFirstReviewsCollectionProductUpdateTargetResponseStatusEnum {

    SUCCESS("SUCCESS"),
    FAILED("FAILED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Reviewv1ReviewFirstReviewsCollectionProductUpdateTargetResponseStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Reviewv1ReviewFirstReviewsCollectionProductUpdateTargetResponseStatusEnum fromValue(String value) {
        for (Reviewv1ReviewFirstReviewsCollectionProductUpdateTargetResponseStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
