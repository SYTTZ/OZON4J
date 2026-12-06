package io.github.syttz.ozon4j.model.premium;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 参数: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量
 */
public enum AnalyticsProductQueriesRequestSortBy {

    BY_SEARCHES("BY_SEARCHES"),
    BY_VIEWS("BY_VIEWS"),
    BY_POSITION("BY_POSITION"),
    BY_CONVERSION("BY_CONVERSION"),
    BY_GMV("BY_GMV");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    AnalyticsProductQueriesRequestSortBy(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static AnalyticsProductQueriesRequestSortBy fromValue(String value) {
        for (AnalyticsProductQueriesRequestSortBy candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
