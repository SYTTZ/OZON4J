package io.github.syttz.ozon4j.model.performance.searchpromo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Статус участия товара в акции Морковск»
 */
public enum Mainpagev1CarrotsStatus {

    CARROTS_STATUS_INVALID("CARROTS_STATUS_INVALID"),
    CARROTS_STATUS_UNAVAILABLE("CARROTS_STATUS_UNAVAILABLE"),
    CARROTS_STATUS_DISABLED("CARROTS_STATUS_DISABLED"),
    CARROTS_STATUS_ENABLED("CARROTS_STATUS_ENABLED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Mainpagev1CarrotsStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Mainpagev1CarrotsStatus fromValue(String value) {
        for (Mainpagev1CarrotsStatus candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
