package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum FilterStatusEnum {

    NEW("NEW"),
    EDITED("EDITED"),
    ACTIVE("ACTIVE"),
    DISABLED("DISABLED"),
    WAITING("WAITING"),
    BROKEN("BROKEN");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    FilterStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static FilterStatusEnum fromValue(String value) {
        for (FilterStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
