package io.github.syttz.ozon4j.model.reviewapibeta;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 评论收集状态: - {@code ACTIVE} 活跃; - {@code COLLECTED} 完成; - {@code STOPPED} 停; - {@code PLANNED} 计划.
 */
public enum Reviewv1ReviewFirstReviewsCollectionProductListDetailedResponseItemsStatusEnum {

    ACTIVE("ACTIVE"),
    COLLECTED("COLLECTED"),
    STOPPED("STOPPED"),
    PLANNED("PLANNED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Reviewv1ReviewFirstReviewsCollectionProductListDetailedResponseItemsStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Reviewv1ReviewFirstReviewsCollectionProductListDetailedResponseItemsStatusEnum fromValue(String value) {
        for (Reviewv1ReviewFirstReviewsCollectionProductListDetailedResponseItemsStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
