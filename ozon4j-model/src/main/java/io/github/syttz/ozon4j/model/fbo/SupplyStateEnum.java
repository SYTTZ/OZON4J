package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 交付状态: - {@code UNSPECIFIED} 未显示; - {@code DATA_FILLING} 填写数据; - {@code READY_TO_SUPPLY} 准备出货; - {@code ACCEPTED_AT_SUPPLY_WAREHOUSE} 在出货地点接受; - {@code REJECTED_AT_SUPPLY_WAREHOUSE} 被拒绝接收; - {@code IN_TRANSIT} 在路上; - {@code ACCEPTED_AT_STORAGE_WAREHOUSE} 在存储仓库接受; - {@code REPORTS_CONFIRMATION_AWAITING}  文件同意; - {@code REPORT_REJECTED} ; - {@code COMPLETED} 已完成; - {@code CANCELLED} 被取消; - {@code OVERDUE} 已过期.
 */
public enum SupplyStateEnum {

    UNSPECIFIED("UNSPECIFIED"),
    DATA_FILLING("DATA_FILLING"),
    READY_TO_SUPPLY("READY_TO_SUPPLY"),
    ACCEPTED_AT_SUPPLY_WAREHOUSE("ACCEPTED_AT_SUPPLY_WAREHOUSE"),
    REJECTED_AT_SUPPLY_WAREHOUSE("REJECTED_AT_SUPPLY_WAREHOUSE"),
    IN_TRANSIT("IN_TRANSIT"),
    ACCEPTED_AT_STORAGE_WAREHOUSE("ACCEPTED_AT_STORAGE_WAREHOUSE"),
    REPORTS_CONFIRMATION_AWAITING("REPORTS_CONFIRMATION_AWAITING"),
    REPORT_REJECTED("REPORT_REJECTED"),
    COMPLETED("COMPLETED"),
    CANCELLED("CANCELLED"),
    OVERDUE("OVERDUE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    SupplyStateEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static SupplyStateEnum fromValue(String value) {
        for (SupplyStateEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
