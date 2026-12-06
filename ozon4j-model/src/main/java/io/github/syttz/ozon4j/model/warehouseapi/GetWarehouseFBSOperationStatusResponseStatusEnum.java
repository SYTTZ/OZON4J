package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 操作状态: - {@code UNSPECIFIED} 未确定; - {@code IN_PROGRESS} 在进程中; - {@code SUCCESS} 已完成; - {@code ERROR} 已错误完成.
 */
public enum GetWarehouseFBSOperationStatusResponseStatusEnum {

    UNSPECIFIED("UNSPECIFIED"),
    IN_PROGRESS("IN_PROGRESS"),
    SUCCESS("SUCCESS"),
    ERROR("ERROR");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    GetWarehouseFBSOperationStatusResponseStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static GetWarehouseFBSOperationStatusResponseStatusEnum fromValue(String value) {
        for (GetWarehouseFBSOperationStatusResponseStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
