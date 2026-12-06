package io.github.syttz.ozon4j.model.certificationapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 参数状态: - {@code VALID} 填写正确; - {@code INVALID} 填写不正确; - {@code MISSING} 填写不正确.
 */
public enum Certificationv2ProductCertificateCreateResponseParamStateEnum {

    VALID("VALID"),
    INVALID("INVALID"),
    MISSING("MISSING");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Certificationv2ProductCertificateCreateResponseParamStateEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Certificationv2ProductCertificateCreateResponseParamStateEnum fromValue(String value) {
        for (Certificationv2ProductCertificateCreateResponseParamStateEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
