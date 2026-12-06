package io.github.syttz.ozon4j.model.reviewapibeta;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 启动回复收集状态: - {@code SUCCESS} 回复收集启动; - {@code FAILED} 错误.
 */
public enum Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateResponseStatusEnum {

    SUCCESS("SUCCESS"),
    FAILED("FAILED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateResponseStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateResponseStatusEnum fromValue(String value) {
        for (Reviewv1ReviewFirstReviewsCollectionPlannedProductActivateResponseStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
