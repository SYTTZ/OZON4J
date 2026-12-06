package io.github.syttz.ozon4j.model.warehouseapi;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 操作类型: - {@code UNSPECIFIED} 未确定; - {@code CREATE_FBS_WAREHOUSE} 创建FBS库; - {@code UPDATE_FBS_WAREHOUSE} 更新FBS库; - {@code SET_FIRST_MILE} 安装第一英里; - {@code WAREHOUSE_ENABLE_DISABLE} 存档或解档FBS库; - {@code WAREHOUSE_PAUSE_UNPAUSE} 启动或关闭rFBS库的暂停.
 */
public enum GetWarehouseFBSOperationStatusResponseTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    CREATE_FBS_WAREHOUSE("CREATE_FBS_WAREHOUSE"),
    UPDATE_FBS_WAREHOUSE("UPDATE_FBS_WAREHOUSE"),
    SET_FIRST_MILE("SET_FIRST_MILE"),
    WAREHOUSE_ENABLE_DISABLE("WAREHOUSE_ENABLE_DISABLE"),
    WAREHOUSE_PAUSE_UNPAUSE("WAREHOUSE_PAUSE_UNPAUSE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    GetWarehouseFBSOperationStatusResponseTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static GetWarehouseFBSOperationStatusResponseTypeEnum fromValue(String value) {
        for (GetWarehouseFBSOperationStatusResponseTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
