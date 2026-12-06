package io.github.syttz.ozon4j.model.premium;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 搜索查询的分类参数是: - {@code CLIENT_COUNT} 查询流行的; - {@code ADD_TO_CART} 加入篮子; - {@code CONVERSION_TO_CART} 转换篮子; - {@code AVG_PRICE} 平均价格.
 */
public enum SearchQueriesTextRequestSortBy {

    CLIENT_COUNT("CLIENT_COUNT"),
    ADD_TO_CART("ADD_TO_CART"),
    CONVERSION_TO_CART("CONVERSION_TO_CART"),
    AVG_PRICE("AVG_PRICE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    SearchQueriesTextRequestSortBy(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static SearchQueriesTextRequestSortBy fromValue(String value) {
        for (SearchQueriesTextRequestSortBy candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
