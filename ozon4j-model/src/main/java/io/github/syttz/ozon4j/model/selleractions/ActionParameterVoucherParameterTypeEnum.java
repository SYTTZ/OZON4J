package io.github.syttz.ozon4j.model.selleractions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 促销代码类型: - {@code UNSPECIFIED} 未确定; - {@code ONE}  促销代码为所有购买者每次订单; - {@code MULTIPLE}  促销代码为所有购买者每次订单数量; - {@code UNIQUE}  促销代码为 1个购买者每次订单.
 */
public enum ActionParameterVoucherParameterTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    ONE("ONE"),
    MULTIPLE("MULTIPLE"),
    UNIQUE("UNIQUE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ActionParameterVoucherParameterTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ActionParameterVoucherParameterTypeEnum fromValue(String value) {
        for (ActionParameterVoucherParameterTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
