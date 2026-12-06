package io.github.syttz.ozon4j.model.deliveryfbp;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 完成的货物状态: - {@code ARCHIVE_STATUS_UNSPECIFIED} 未确定; - {@code COMPLETED} 已完成; - {@code REJECTED_AT_SUPPLY_WAREHOUSE} 被仓库拒绝; - {@code CANCELLED_BY_SELLER} 被卖家取消.
 */
public enum V1ArchiveStatusEnum {

    ARCHIVE_STATUS_UNSPECIFIED("ARCHIVE_STATUS_UNSPECIFIED"),
    COMPLETED("COMPLETED"),
    REJECTED_AT_SUPPLY_WAREHOUSE("REJECTED_AT_SUPPLY_WAREHOUSE"),
    CANCELLED_BY_SELLER("CANCELLED_BY_SELLER");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1ArchiveStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1ArchiveStatusEnum fromValue(String value) {
        for (V1ArchiveStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
