package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 输入关于司机和汽车的数据状态: - {@code Unknown}  状态未知; - {@code Success}  数据显示; - {@code InProgress}  数据正在处理; - {@code Failed}  无法处理数据.
 */
public enum V1SupplyOrderPassStatusResponseStatus {

    Unknown("Unknown"),
    Success("Success"),
    InProgress("InProgress"),
    Failed("Failed");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1SupplyOrderPassStatusResponseStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1SupplyOrderPassStatusResponseStatus fromValue(String value) {
        for (V1SupplyOrderPassStatusResponseStatus candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
