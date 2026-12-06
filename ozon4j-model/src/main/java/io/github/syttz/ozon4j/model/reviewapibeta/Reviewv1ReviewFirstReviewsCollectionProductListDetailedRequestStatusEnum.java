package io.github.syttz.ozon4j.model.reviewapibeta;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 评论收集状态: - {@code ALL} 所有状态; - {@code ACTIVE} 活跃; - {@code STOPPED} 停; - {@code COLLECTED} 完成; - {@code PLANNED} 计划.
 */
public enum Reviewv1ReviewFirstReviewsCollectionProductListDetailedRequestStatusEnum {

    ALL("ALL"),
    ACTIVE("ACTIVE"),
    STOPPED("STOPPED"),
    COLLECTED("COLLECTED"),
    PLANNED("PLANNED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Reviewv1ReviewFirstReviewsCollectionProductListDetailedRequestStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Reviewv1ReviewFirstReviewsCollectionProductListDetailedRequestStatusEnum fromValue(String value) {
        for (Reviewv1ReviewFirstReviewsCollectionProductListDetailedRequestStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
