package io.github.syttz.ozon4j.model.performance.shared;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Ошибка при включении или отключении продвижения
 */
public enum CarrotsCarrotError {

    CARROT_ERROR_NONE("CARROT_ERROR_NONE"),
    CARROT_ERROR_INVALID_PRICE("CARROT_ERROR_INVALID_PRICE"),
    CARROT_ERROR_INVALID_PRODUCT("CARROT_ERROR_INVALID_PRODUCT"),
    CARROT_ERROR_OTHER("CARROT_ERROR_OTHER");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    CarrotsCarrotError(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static CarrotsCarrotError fromValue(String value) {
        for (CarrotsCarrotError candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
