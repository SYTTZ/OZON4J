package io.github.syttz.ozon4j.model.reviewapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 收购者留下回复的订单状态: - {@code DELIVERED} 已交付; - {@code CANCELLED} 已取消.
 */
public enum Reviewv2ReviewListV2ResponseReviewOrderStatusEnum {

    DELIVERED("DELIVERED"),
    CANCELLED("CANCELLED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Reviewv2ReviewListV2ResponseReviewOrderStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Reviewv2ReviewListV2ResponseReviewOrderStatusEnum fromValue(String value) {
        for (Reviewv2ReviewListV2ResponseReviewOrderStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
