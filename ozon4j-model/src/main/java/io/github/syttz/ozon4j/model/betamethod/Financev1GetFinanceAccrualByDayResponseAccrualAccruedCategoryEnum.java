package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 计算类型: - {@code UNSPECIFIED} 未确定; - {@code POSTING}  发送计算; - {@code ITEM}  商品计算; - {@code NON_ITEM}  卖家不绑定到货物计算; - {@code CONTAINER_FEES}  容器计算.
 */
public enum Financev1GetFinanceAccrualByDayResponseAccrualAccruedCategoryEnum {

    UNSPECIFIED("UNSPECIFIED"),
    POSTING("POSTING"),
    ITEM("ITEM"),
    NON_ITEM("NON_ITEM"),
    CONTAINER_FEES("CONTAINER_FEES");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Financev1GetFinanceAccrualByDayResponseAccrualAccruedCategoryEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Financev1GetFinanceAccrualByDayResponseAccrualAccruedCategoryEnum fromValue(String value) {
        for (Financev1GetFinanceAccrualByDayResponseAccrualAccruedCategoryEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
