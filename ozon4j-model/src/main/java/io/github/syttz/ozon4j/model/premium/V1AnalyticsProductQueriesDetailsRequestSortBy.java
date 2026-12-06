package io.github.syttz.ozon4j.model.premium;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 参数: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: - 查询数量: 根据{@code BY_VIEWS},{@code BY_POSITION}和{@code BY_CONVERSION}的参数,只有注册 [Premium](https://seller-edu.ozon.ru/seller-rating/about-rating/premium-program)或 [Premium Plus](https://seller-edu.ozon.ru/seller-rating/about-rating/subscription-premium-plus).
 */
public enum V1AnalyticsProductQueriesDetailsRequestSortBy {

    BY_SEARCHES("BY_SEARCHES"),
    BY_VIEWS("BY_VIEWS"),
    BY_POSITION("BY_POSITION"),
    BY_CONVERSION("BY_CONVERSION"),
    BY_GMV("BY_GMV");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1AnalyticsProductQueriesDetailsRequestSortBy(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1AnalyticsProductQueriesDetailsRequestSortBy fromValue(String value) {
        for (V1AnalyticsProductQueriesDetailsRequestSortBy candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
