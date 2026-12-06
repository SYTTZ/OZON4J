package io.github.syttz.ozon4j.model.pricesstocks;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 实现价格策略自动应用: - {@code ENABLED} 启用. 设置对股票和策略的限制值在 {@code min_price} 参数中. - {@code DISABLED} 关闭. 删除商品从策略中. - {@code UNKNOWN} 不改变.
 */
public enum ProductImportProductsPricesRequestPricePricestrategyenabled {

    UNKNOWN("UNKNOWN"),
    ENABLED("ENABLED"),
    DISABLED("DISABLED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ProductImportProductsPricesRequestPricePricestrategyenabled(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ProductImportProductsPricesRequestPricePricestrategyenabled fromValue(String value) {
        for (ProductImportProductsPricesRequestPricePricestrategyenabled candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
