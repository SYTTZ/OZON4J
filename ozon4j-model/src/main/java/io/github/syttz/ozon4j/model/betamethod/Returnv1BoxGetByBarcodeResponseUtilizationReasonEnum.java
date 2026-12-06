package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 废弃的原因: - {@code UNSPECIFIED} 未说明; - {@code SELLER_DEMAND} 你订购了废弃; - {@code EXPIRATION} 产品使用期限过期; - {@code DEFECT_1P} 结婚; - {@code COMPENSATED_BOX_WAS_FOUND} 发现了补偿盒; - {@code STORAGE_FAULT} 仓库错误; - {@code STORAGE_RULES_VIOLATION} 违反了储存规则.
 */
public enum Returnv1BoxGetByBarcodeResponseUtilizationReasonEnum {

    UNSPECIFIED("UNSPECIFIED"),
    SELLER_DEMAND("SELLER_DEMAND"),
    EXPIRATION("EXPIRATION"),
    DEFECT_1P("DEFECT_1P"),
    COMPENSATED_BOX_WAS_FOUND("COMPENSATED_BOX_WAS_FOUND"),
    STORAGE_FAULT("STORAGE_FAULT"),
    STORAGE_RULES_VIOLATION("STORAGE_RULES_VIOLATION");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Returnv1BoxGetByBarcodeResponseUtilizationReasonEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Returnv1BoxGetByBarcodeResponseUtilizationReasonEnum fromValue(String value) {
        for (Returnv1BoxGetByBarcodeResponseUtilizationReasonEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
