package io.github.syttz.ozon4j.model.reviewapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 收回的新状态: - {@code NEW} 新; - {@code VIEWED} 查看; - {@code PROCESSED} 处理.
 */
public enum Reviewv2ReviewChangeStatusV2RequestStatusEnum {

    NEW("NEW"),
    VIEWED("VIEWED"),
    PROCESSED("PROCESSED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Reviewv2ReviewChangeStatusV2RequestStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Reviewv2ReviewChangeStatusV2RequestStatusEnum fromValue(String value) {
        for (Reviewv2ReviewChangeStatusV2RequestStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
