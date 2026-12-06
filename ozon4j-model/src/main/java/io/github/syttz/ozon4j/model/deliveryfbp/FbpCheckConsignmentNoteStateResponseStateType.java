package io.github.syttz.ozon4j.model.deliveryfbp;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 发电状态: - {@code STATE_TYPE_UNSPECIFIED} 未确定; - {@code IN_PROGRESS} 在进程中; - {@code FINISHED} 成功完成; - {@code FAILED} 错误.
 */
public enum FbpCheckConsignmentNoteStateResponseStateType {

    STATE_TYPE_UNSPECIFIED("STATE_TYPE_UNSPECIFIED"),
    IN_PROGRESS("IN_PROGRESS"),
    FINISHED("FINISHED"),
    FAILED("FAILED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    FbpCheckConsignmentNoteStateResponseStateType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static FbpCheckConsignmentNoteStateResponseStateType fromValue(String value) {
        for (FbpCheckConsignmentNoteStateResponseStateType candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
