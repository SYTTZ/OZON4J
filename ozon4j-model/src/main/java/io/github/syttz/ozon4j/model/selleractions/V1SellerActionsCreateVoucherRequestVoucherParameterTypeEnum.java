package io.github.syttz.ozon4j.model.selleractions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 促销代码类型: - {@code ONE}  促销代码为所有购买者每一个订单; - {@code MULTIPLE}  促销代码为所有购买者每一个订单数量; - {@code UNIQUE}  促销代码为 1 购买者每一个订单.
 */
public enum V1SellerActionsCreateVoucherRequestVoucherParameterTypeEnum {

    ONE("ONE"),
    MULTIPLE("MULTIPLE"),
    UNIQUE("UNIQUE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1SellerActionsCreateVoucherRequestVoucherParameterTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1SellerActionsCreateVoucherRequestVoucherParameterTypeEnum fromValue(String value) {
        for (V1SellerActionsCreateVoucherRequestVoucherParameterTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
