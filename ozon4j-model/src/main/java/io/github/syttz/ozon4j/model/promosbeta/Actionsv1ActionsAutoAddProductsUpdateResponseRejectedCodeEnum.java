package io.github.syttz.ozon4j.model.promosbeta;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 错误代码: - {@code NOT_FOUND} 商品未找到; - {@code NO_CHANGES} 没有变化; - {@code STOCK_REQUIRED} 商品余额不够用于股票; - {@code INVALID_ACTION_PRICE} 股票价格不正确; - {@code MAX_ACTION_PRICE} 股票价格高于最大; - {@code REJECTED_LOW_PRICE} 股票价格低于最低; - {@code INVALID_CURRENCY} 货币价格不正确.
 */
public enum Actionsv1ActionsAutoAddProductsUpdateResponseRejectedCodeEnum {

    NOT_FOUND("NOT_FOUND"),
    NO_CHANGES("NO_CHANGES"),
    STOCK_REQUIRED("STOCK_REQUIRED"),
    INVALID_ACTION_PRICE("INVALID_ACTION_PRICE"),
    MAX_ACTION_PRICE("MAX_ACTION_PRICE"),
    REJECTED_LOW_PRICE("REJECTED_LOW_PRICE"),
    INVALID_CURRENCY("INVALID_CURRENCY");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Actionsv1ActionsAutoAddProductsUpdateResponseRejectedCodeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Actionsv1ActionsAutoAddProductsUpdateResponseRejectedCodeEnum fromValue(String value) {
        for (Actionsv1ActionsAutoAddProductsUpdateResponseRejectedCodeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
