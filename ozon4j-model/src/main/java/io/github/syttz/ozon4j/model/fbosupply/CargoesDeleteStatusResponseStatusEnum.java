package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 可能的状态: - {@code SUCCESS}  货位被删除, - {@code IN_PROGRESS}  货位在删除过程中, - {@code ERROR}  货位被删除时出现错误.
 */
public enum CargoesDeleteStatusResponseStatusEnum {

    SUCCESS("SUCCESS"),
    IN_PROGRESS("IN_PROGRESS"),
    ERROR("ERROR");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    CargoesDeleteStatusResponseStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static CargoesDeleteStatusResponseStatusEnum fromValue(String value) {
        for (CargoesDeleteStatusResponseStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
