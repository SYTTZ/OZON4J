package io.github.syttz.ozon4j.model.performance.campaign;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Статус кампании
 */
public enum AdvcamptypeAutostopStatus {

    AUTOSTOP_STATUS_NONE("AUTOSTOP_STATUS_NONE"),
    AUTOSTOP_STATUS_ENABLED("AUTOSTOP_STATUS_ENABLED"),
    AUTOSTOP_STATUS_DISABLED("AUTOSTOP_STATUS_DISABLED"),
    AUTOSTOP_STATUS_STOPPED("AUTOSTOP_STATUS_STOPPED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    AdvcamptypeAutostopStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static AdvcamptypeAutostopStatus fromValue(String value) {
        for (AdvcamptypeAutostopStatus candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
