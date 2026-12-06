package io.github.syttz.ozon4j.model.reviewapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 回复状态: - {@code ALL} 所有; - {@code NEW} 新; - {@code VIEWED} 查看; - {@code PROCESSED} 处理.
 */
public enum Reviewv2ReviewListV2RequestFiltersStatusEnum {

    ALL("ALL"),
    NEW("NEW"),
    VIEWED("VIEWED"),
    PROCESSED("PROCESSED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Reviewv2ReviewListV2RequestFiltersStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Reviewv2ReviewListV2RequestFiltersStatusEnum fromValue(String value) {
        for (Reviewv2ReviewListV2RequestFiltersStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
