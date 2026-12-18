package io.github.syttz.ozon4j.model.performance.statistics;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Тип запрашиваемого отчёта
 */
public enum ExtstatStatisticsResponseKind {

    STATS("STATS"),
    SEARCH_PHRASES("SEARCH_PHRASES"),
    ATTRIBUTION("ATTRIBUTION"),
    VIDEO("VIDEO");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ExtstatStatisticsResponseKind(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ExtstatStatisticsResponseKind fromValue(String value) {
        for (ExtstatStatisticsResponseKind candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
