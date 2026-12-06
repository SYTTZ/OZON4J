package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 交付申请的状态: - {@code UNSPECIFIED} 未确定; - {@code DATA_FILLING} 填写数据; - {@code READY_TO_SUPPLY} 准备出货; - {@code ACCEPTED_AT_SUPPLY_WAREHOUSE} 在出货地点接受; - {@code IN_TRANSIT} 在路上; - {@code ACCEPTANCE_AT_STORAGE_WAREHOUSE} 在仓库接收; - {@code REPORTS_CONFIRMATION_AWAITING} 争议的协议; - {@code REPORT_REJECTED} ; - {@code COMPLETED} 完成; - {@code REJECTED_AT_SUPPLY_WAREHOUSE} 被拒绝接收; - {@code CANCELLED} 被取消; - ZZX111X 被推迟.
 */
public enum SupplyOrderDetailsResponseOrderStateEnum {

    UNSPECIFIED("UNSPECIFIED"),
    DATA_FILLING("DATA_FILLING"),
    READY_TO_SUPPLY("READY_TO_SUPPLY"),
    ACCEPTED_AT_SUPPLY_WAREHOUSE("ACCEPTED_AT_SUPPLY_WAREHOUSE"),
    IN_TRANSIT("IN_TRANSIT"),
    ACCEPTANCE_AT_STORAGE_WAREHOUSE("ACCEPTANCE_AT_STORAGE_WAREHOUSE"),
    REPORTS_CONFIRMATION_AWAITING("REPORTS_CONFIRMATION_AWAITING"),
    REPORT_REJECTED("REPORT_REJECTED"),
    COMPLETED("COMPLETED"),
    REJECTED_AT_SUPPLY_WAREHOUSE("REJECTED_AT_SUPPLY_WAREHOUSE"),
    CANCELLED("CANCELLED"),
    OVERDUE("OVERDUE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    SupplyOrderDetailsResponseOrderStateEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static SupplyOrderDetailsResponseOrderStateEnum fromValue(String value) {
        for (SupplyOrderDetailsResponseOrderStateEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
