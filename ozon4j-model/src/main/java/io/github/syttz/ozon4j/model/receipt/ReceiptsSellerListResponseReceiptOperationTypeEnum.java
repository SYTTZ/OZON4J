package io.github.syttz.ozon4j.model.receipt;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 操作类型: - {@code UNSPECIFIED} 未确定; - {@code COMMODITY} 货物操作.
 */
public enum ReceiptsSellerListResponseReceiptOperationTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    COMMODITY("COMMODITY");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    ReceiptsSellerListResponseReceiptOperationTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ReceiptsSellerListResponseReceiptOperationTypeEnum fromValue(String value) {
        for (ReceiptsSellerListResponseReceiptOperationTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
