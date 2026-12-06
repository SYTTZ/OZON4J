package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 现实情况: 变化折扣数量. 变化可能的值: - {@code ERROR}  变化折扣时错误. 调用方法 [/v1/product/stairway-discount/by-quantity/set](#operation/ProductAPI_SetProductStairwayDiscountByQuantity) 再次. - {@code IN_PROCESS}  变化过程中. - {@code SUCCESS}  变化折扣适用于商品.
 */
public enum StatusEnum {

    IN_PROCESS("IN_PROCESS"),
    ERROR("ERROR"),
    SUCCESS("SUCCESS");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    StatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static StatusEnum fromValue(String value) {
        for (StatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
