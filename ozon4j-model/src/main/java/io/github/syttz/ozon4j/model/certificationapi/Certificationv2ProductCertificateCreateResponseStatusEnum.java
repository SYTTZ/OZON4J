package io.github.syttz.ozon4j.model.certificationapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 证书状态: - {@code INCOMPLETE} 未上传,某些参数传输错误; - {@code COMPLETED} 已上传.
 */
public enum Certificationv2ProductCertificateCreateResponseStatusEnum {

    INCOMPLETE("INCOMPLETE"),
    COMPLETED("COMPLETED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Certificationv2ProductCertificateCreateResponseStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Certificationv2ProductCertificateCreateResponseStatusEnum fromValue(String value) {
        for (Certificationv2ProductCertificateCreateResponseStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
