package io.github.syttz.ozon4j.model.deliveryfbp;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 发电状态: - {@code STATUS_UNSPECIFIED} 未确定; - {@code NOT_EXIST} 不存在; - {@code PROCESSING} 在进程中; - {@code EXIST} 完成; - {@code ERROR} 错误.
 */
public enum V1FbpCheckActStateResponseStatus {

    STATUS_UNSPECIFIED("STATUS_UNSPECIFIED"),
    NOT_EXIST("NOT_EXIST"),
    PROCESSING("PROCESSING"),
    EXIST("EXIST"),
    ERROR("ERROR");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1FbpCheckActStateResponseStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1FbpCheckActStateResponseStatus fromValue(String value) {
        for (V1FbpCheckActStateResponseStatus candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
