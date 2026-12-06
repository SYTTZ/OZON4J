package io.github.syttz.ozon4j.model.premium;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 排序方向: - 随着减少的{@code DESCENDING} ; - 随着增长的{@code ASCENDING}.
 */
public enum AnalyticsProductQueriesRequestSortDir {

    DESCENDING("DESCENDING"),
    ASCENDING("ASCENDING");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    AnalyticsProductQueriesRequestSortDir(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static AnalyticsProductQueriesRequestSortDir fromValue(String value) {
        for (AnalyticsProductQueriesRequestSortDir candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
