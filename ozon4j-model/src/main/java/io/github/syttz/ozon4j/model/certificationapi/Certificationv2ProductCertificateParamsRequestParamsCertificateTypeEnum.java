package io.github.syttz.ozon4j.model.certificationapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 证书类型: - {@code UNKNOWN} 未知; - {@code CERTIFICATE_OF_CONFORMITY} 符合性证书; - {@code DECLARATION} 符合性声明; - {@code CERTIFICATE_OF_REGISTRATION} 国注册证书; - {@code REGISTRATION_CERTIFICATE} 注册证书; - {@code REFUSED_LETTER} 拒绝信; - {@code VETERINARY_COVER_DOCUMENT} 兽医护照证书; - {@code SAFETY_DATA_SHEET} 安全护照.
 */
public enum Certificationv2ProductCertificateParamsRequestParamsCertificateTypeEnum {

    UNKNOWN("UNKNOWN"),
    CERTIFICATE_OF_CONFORMITY("CERTIFICATE_OF_CONFORMITY"),
    DECLARATION("DECLARATION"),
    CERTIFICATE_OF_REGISTRATION("CERTIFICATE_OF_REGISTRATION"),
    REGISTRATION_CERTIFICATE("REGISTRATION_CERTIFICATE"),
    REFUSED_LETTER("REFUSED_LETTER"),
    VETERINARY_COVER_DOCUMENT("VETERINARY_COVER_DOCUMENT"),
    SAFETY_DATA_SHEET("SAFETY_DATA_SHEET");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Certificationv2ProductCertificateParamsRequestParamsCertificateTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Certificationv2ProductCertificateParamsRequestParamsCertificateTypeEnum fromValue(String value) {
        for (Certificationv2ProductCertificateParamsRequestParamsCertificateTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
