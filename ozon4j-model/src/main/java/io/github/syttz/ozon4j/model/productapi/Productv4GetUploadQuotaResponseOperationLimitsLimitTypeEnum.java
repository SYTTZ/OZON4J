package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 现在的限制: - 没有显示{@code UNSPECIFIED} ; - 已被提及的限制.
 */
public enum Productv4GetUploadQuotaResponseOperationLimitsLimitTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    RATE_LIMIT_PER_MINUTE("RATE_LIMIT_PER_MINUTE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Productv4GetUploadQuotaResponseOperationLimitsLimitTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Productv4GetUploadQuotaResponseOperationLimitsLimitTypeEnum fromValue(String value) {
        for (Productv4GetUploadQuotaResponseOperationLimitsLimitTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
