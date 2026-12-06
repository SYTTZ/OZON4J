package io.github.syttz.ozon4j.model.reviewapibeta;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 评论收集的状态: - {@code SUCCESS}  评论收集的状态已改变; - {@code FAILED}  错误.
 */
public enum Reviewv1ReviewFirstReviewsCollectionProductToggleResponseStatusEnum {

    SUCCESS("SUCCESS"),
    FAILED("FAILED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Reviewv1ReviewFirstReviewsCollectionProductToggleResponseStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Reviewv1ReviewFirstReviewsCollectionProductToggleResponseStatusEnum fromValue(String value) {
        for (Reviewv1ReviewFirstReviewsCollectionProductToggleResponseStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
