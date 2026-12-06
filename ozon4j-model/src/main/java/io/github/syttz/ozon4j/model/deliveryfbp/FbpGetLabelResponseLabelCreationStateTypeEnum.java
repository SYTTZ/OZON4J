package io.github.syttz.ozon4j.model.deliveryfbp;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 标签生成任务的状态: - {@code UNSPECIFIED} 未确定; - {@code IN_PROGRESS} 在生成过程中; - {@code FINISHED} 生成成功完成; - {@code FAILED} 生成错误完成.
 */
public enum FbpGetLabelResponseLabelCreationStateTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    IN_PROGRESS("IN_PROGRESS"),
    FINISHED("FINISHED"),
    FAILED("FAILED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    FbpGetLabelResponseLabelCreationStateTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static FbpGetLabelResponseLabelCreationStateTypeEnum fromValue(String value) {
        for (FbpGetLabelResponseLabelCreationStateTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
