package io.github.syttz.ozon4j.model.receipt;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 支票类型: - {@code INCOMING} 销售支票; - {@code REFUND} 退款支票.
 */
public enum V1UploadReceiptRequestTypeEnum {

    INCOMING("INCOMING"),
    REFUND("REFUND");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1UploadReceiptRequestTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1UploadReceiptRequestTypeEnum fromValue(String value) {
        for (V1UploadReceiptRequestTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
