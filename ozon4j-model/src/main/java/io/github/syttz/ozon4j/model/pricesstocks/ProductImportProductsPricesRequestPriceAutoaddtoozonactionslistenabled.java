package io.github.syttz.ozon4j.model.pricesstocks;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 为了启动和关闭在股票中自动添加商品的属性: - 启动{@code ENABLED} ; - 关闭{@code DISABLED} ; - 没有改变{@code UNKNOWN},默认传输.例如,如果你以前已经启动了自动添加商品在股票中,但不想关闭它,请传输{@code UNKNOWN}.
 */
public enum ProductImportProductsPricesRequestPriceAutoaddtoozonactionslistenabled {

    UNKNOWN("UNKNOWN"),
    ENABLED("ENABLED"),
    DISABLED("DISABLED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ProductImportProductsPricesRequestPriceAutoaddtoozonactionslistenabled(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ProductImportProductsPricesRequestPriceAutoaddtoozonactionslistenabled fromValue(String value) {
        for (ProductImportProductsPricesRequestPriceAutoaddtoozonactionslistenabled candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
