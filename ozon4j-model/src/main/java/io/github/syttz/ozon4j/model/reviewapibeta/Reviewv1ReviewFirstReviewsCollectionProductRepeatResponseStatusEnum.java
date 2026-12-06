package io.github.syttz.ozon4j.model.reviewapibeta;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 评论收集状态: - {@code SUCCESS}  评论收集启动; - {@code FAILED}  错误.
 */
public enum Reviewv1ReviewFirstReviewsCollectionProductRepeatResponseStatusEnum {

    SUCCESS("SUCCESS"),
    FAILED("FAILED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Reviewv1ReviewFirstReviewsCollectionProductRepeatResponseStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Reviewv1ReviewFirstReviewsCollectionProductRepeatResponseStatusEnum fromValue(String value) {
        for (Reviewv1ReviewFirstReviewsCollectionProductRepeatResponseStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
