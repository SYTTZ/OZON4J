package io.github.syttz.ozon4j.model.selleractions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 股票的状态: - {@code ACTIVE} 活跃; - {@code ENDED} 完成; - {@code PLANNED} 计划; - {@code PAUSED} 暂停.
 */
public enum SellerActionsListRequestStatusEnum {

    ACTIVE("ACTIVE"),
    ENDED("ENDED"),
    PLANNED("PLANNED"),
    PAUSED("PAUSED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    SellerActionsListRequestStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static SellerActionsListRequestStatusEnum fromValue(String value) {
        for (SellerActionsListRequestStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
