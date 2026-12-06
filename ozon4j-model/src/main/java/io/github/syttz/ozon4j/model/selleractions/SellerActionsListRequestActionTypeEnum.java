package io.github.syttz.ozon4j.model.selleractions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 活动机械: - {@code DISCOUNT} 折扣; - {@code VOUCHER_DISCOUNT} 折扣按促销码; - {@code DISCOUNT_WITH_CONDITION} 折扣订单金额; - {@code INSTALLMENT} 无利息分期; - {@code INDIVIDUAL_DISCOUNT_BY_PRODUCTS} 销售者的奖金; - {@code OZON_ACCOUNT_DISCOUNT} 加大折扣与银行奥森卡; - {@code MULTI_LEVEL_DISCOUNT_ON_AMOUNT} 多层次折扣金额.
 */
public enum SellerActionsListRequestActionTypeEnum {

    DISCOUNT("DISCOUNT"),
    VOUCHER_DISCOUNT("VOUCHER_DISCOUNT"),
    DISCOUNT_WITH_CONDITION("DISCOUNT_WITH_CONDITION"),
    INSTALLMENT("INSTALLMENT"),
    INDIVIDUAL_DISCOUNT_BY_PRODUCTS("INDIVIDUAL_DISCOUNT_BY_PRODUCTS"),
    OZON_ACCOUNT_DISCOUNT("OZON_ACCOUNT_DISCOUNT"),
    MULTI_LEVEL_DISCOUNT_ON_AMOUNT("MULTI_LEVEL_DISCOUNT_ON_AMOUNT");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    SellerActionsListRequestActionTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static SellerActionsListRequestActionTypeEnum fromValue(String value) {
        for (SellerActionsListRequestActionTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
