package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 时间段的日期类型: - 发货地点本地时间的{@code BY_LOCAL_TIME} ; - UTC时间的{@code BY_UTC_TIME}.
 */
public enum TimeslotFromRangeTimeslotFilterTypeEnum {

    BY_LOCAL_TIME("BY_LOCAL_TIME"),
    BY_UTC_TIME("BY_UTC_TIME");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    TimeslotFromRangeTimeslotFilterTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static TimeslotFromRangeTimeslotFilterTypeEnum fromValue(String value) {
        for (TimeslotFromRangeTimeslotFilterTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
