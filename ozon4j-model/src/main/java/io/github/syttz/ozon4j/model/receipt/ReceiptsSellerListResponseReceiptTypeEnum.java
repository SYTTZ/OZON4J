package io.github.syttz.ozon4j.model.receipt;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 支票类型: - {@code UNSPECIFIED} 未确定; - {@code INCOMING} 销售支票; - {@code REFUND} 回报支票.
 */
public enum ReceiptsSellerListResponseReceiptTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    INCOMING("INCOMING"),
    REFUND("REFUND");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ReceiptsSellerListResponseReceiptTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ReceiptsSellerListResponseReceiptTypeEnum fromValue(String value) {
        for (ReceiptsSellerListResponseReceiptTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
