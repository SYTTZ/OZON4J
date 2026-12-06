package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 第一英里型号是{@code PICK_UP}或{@code DROP_OFF}.
 */
public enum FirstMileTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    PICK_UP("PICK_UP"),
    DROP_OFF("DROP_OFF");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    FirstMileTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static FirstMileTypeEnum fromValue(String value) {
        for (FirstMileTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
