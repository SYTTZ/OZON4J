package io.github.syttz.ozon4j.model.certificationapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 认证标准: - {@code UNKNOWN} 未知; - {@code EAEU}  欧盟认证标准; - {@code NATIONAL}  认证国家标准; - {@code CHEMICAL_PRODUCTS}  化学产品安全护照; - {@code SAFETY_DATA_SHEET}  安全护照; - {@code REJECTION_LETTER} 拒绝信.
 */
public enum Certificationv2ProductCertificateParamsRequestParamsAccordanceTypeEnum {

    UNKNOWN("UNKNOWN"),
    EAEU("EAEU"),
    NATIONAL("NATIONAL"),
    CHEMICAL_PRODUCTS("CHEMICAL_PRODUCTS"),
    SAFETY_DATA_SHEET("SAFETY_DATA_SHEET"),
    REJECTION_LETTER("REJECTION_LETTER");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Certificationv2ProductCertificateParamsRequestParamsAccordanceTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Certificationv2ProductCertificateParamsRequestParamsAccordanceTypeEnum fromValue(String value) {
        for (Certificationv2ProductCertificateParamsRequestParamsAccordanceTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
