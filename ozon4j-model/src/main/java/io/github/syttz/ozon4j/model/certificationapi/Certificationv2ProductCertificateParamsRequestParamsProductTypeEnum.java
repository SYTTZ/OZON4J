package io.github.syttz.ozon4j.model.certificationapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 商品类型: - {@code UNKNOWN} 未知; - {@code PRODUCTS_SUBJECT_TO_REGISTRATION} 应国有注册的产品; - {@code PESTICIDE} 杀虫剂; - {@code AGROCHEMICAL} 农产品化剂; - {@code FEED_ADDITIVE} 料添加剂; - {@code MEDICAL_PRODUCT} 医疗产品; - {@code MEDICINE} 药物药物; - {@code VETERINARY_DRUG} 兽药药; - {@code PHARMACEUTICAL_SUBSTANCE} 药物成分.
 */
public enum Certificationv2ProductCertificateParamsRequestParamsProductTypeEnum {

    UNKNOWN("UNKNOWN"),
    PRODUCTS_SUBJECT_TO_REGISTRATION("PRODUCTS_SUBJECT_TO_REGISTRATION"),
    PESTICIDE("PESTICIDE"),
    AGROCHEMICAL("AGROCHEMICAL"),
    FEED_ADDITIVE("FEED_ADDITIVE"),
    MEDICAL_PRODUCT("MEDICAL_PRODUCT"),
    MEDICINE("MEDICINE"),
    VETERINARY_DRUG("VETERINARY_DRUG"),
    PHARMACEUTICAL_SUBSTANCE("PHARMACEUTICAL_SUBSTANCE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Certificationv2ProductCertificateParamsRequestParamsProductTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Certificationv2ProductCertificateParamsRequestParamsProductTypeEnum fromValue(String value) {
        for (Certificationv2ProductCertificateParamsRequestParamsProductTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
