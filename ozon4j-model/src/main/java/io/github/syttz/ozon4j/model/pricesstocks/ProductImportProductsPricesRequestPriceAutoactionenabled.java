package io.github.syttz.ozon4j.model.pricesstocks;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 为了启动和关闭自动应用可用的Ozon股票的属性: - 启动{@code ENABLED}; - 关闭{@code DISABLED}; - 没有改变{@code UNKNOWN}; 默认传输. 例如,如果你之前启动了自动增添,但不想关闭它,请传输{@code UNKNOWN}. 如果您在此参数中传输{@code ENABLED},则将最低价格值设置在{@code min_price}参数中.
 */
public enum ProductImportProductsPricesRequestPriceAutoactionenabled {

    UNKNOWN("UNKNOWN"),
    ENABLED("ENABLED"),
    DISABLED("DISABLED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ProductImportProductsPricesRequestPriceAutoactionenabled(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ProductImportProductsPricesRequestPriceAutoactionenabled fromValue(String value) {
        for (ProductImportProductsPricesRequestPriceAutoactionenabled candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
