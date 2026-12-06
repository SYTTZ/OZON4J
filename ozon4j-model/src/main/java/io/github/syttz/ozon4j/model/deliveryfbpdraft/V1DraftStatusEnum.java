package io.github.syttz.ozon4j.model.deliveryfbpdraft;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 图案的状态: - {@code DRAFT_STATUS_UNSPECIFIED} 未确定; - {@code NEW} 新; - {@code SUPPLY_VARIANT_CONFIRMATION} 等待确认; - {@code SUPPLY_NOT_CONFIRMED} 被仓库拒绝.
 */
public enum V1DraftStatusEnum {

    DRAFT_STATUS_UNSPECIFIED("DRAFT_STATUS_UNSPECIFIED"),
    NEW("NEW"),
    SUPPLY_VARIANT_CONFIRMATION("SUPPLY_VARIANT_CONFIRMATION"),
    SUPPLY_NOT_CONFIRMED("SUPPLY_NOT_CONFIRMED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1DraftStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1DraftStatusEnum fromValue(String value) {
        for (V1DraftStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
