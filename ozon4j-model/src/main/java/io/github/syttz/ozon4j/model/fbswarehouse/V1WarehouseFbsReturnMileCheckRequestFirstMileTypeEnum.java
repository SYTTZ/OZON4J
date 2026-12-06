package io.github.syttz.ozon4j.model.fbswarehouse;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 第一个英里的类型: - {@code PICK_UP} 向快递员发送订单; - {@code DROP_OFF} 向接收点发送订单.
 */
public enum V1WarehouseFbsReturnMileCheckRequestFirstMileTypeEnum {

    PICK_UP("PICK_UP"),
    DROP_OFF("DROP_OFF");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1WarehouseFbsReturnMileCheckRequestFirstMileTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1WarehouseFbsReturnMileCheckRequestFirstMileTypeEnum fromValue(String value) {
        for (V1WarehouseFbsReturnMileCheckRequestFirstMileTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
