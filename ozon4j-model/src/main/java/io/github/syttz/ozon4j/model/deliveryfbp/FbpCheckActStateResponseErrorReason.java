package io.github.syttz.ozon4j.model.deliveryfbp;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 发电错误: - {@code ERROR_REASON_UNSPECIFIED} 未确定; - {@code INVALID_COMPANY} 错误的公司; - {@code FILE_NOT_FOUND} 文件未找到; - {@code GENERATE_TIMEOUT_REACHED} 发电时间过去了; - {@code GENERATION_ERROR} 发电时的错误.
 */
public enum FbpCheckActStateResponseErrorReason {

    ERROR_REASON_UNSPECIFIED("ERROR_REASON_UNSPECIFIED"),
    INVALID_COMPANY("INVALID_COMPANY"),
    FILE_NOT_FOUND("FILE_NOT_FOUND"),
    GENERATE_TIMEOUT_REACHED("GENERATE_TIMEOUT_REACHED"),
    GENERATION_ERROR("GENERATION_ERROR");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    FbpCheckActStateResponseErrorReason(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static FbpCheckActStateResponseErrorReason fromValue(String value) {
        for (FbpCheckActStateResponseErrorReason candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
