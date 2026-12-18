package io.github.syttz.ozon4j.model.performance.statistics;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Тип группировки по времени
 */
public enum ExtstatisticsGroupBy {

    NO_GROUP_BY("NO_GROUP_BY"),
    DATE("DATE"),
    START_OF_WEEK("START_OF_WEEK"),
    START_OF_MONTH("START_OF_MONTH");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ExtstatisticsGroupBy(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ExtstatisticsGroupBy fromValue(String value) {
        for (ExtstatisticsGroupBy candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
