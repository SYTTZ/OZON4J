package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 交货状态: - {@code UNSPECIFIED}  状态未显示; - {@code DATA_FILLING}  填写数据; - {@code READY_TO_SUPPLY}  准备出货; - {@code ACCEPTED_AT_SUPPLY_WAREHOUSE}  在出货地点接受; - {@code IN_TRANSIT}  在路上; - {@code ACCEPTANCE_AT_STORAGE_WAREHOUSE}  收藏在仓库; - {@code REPORTS_CONFIRMATION_AWAITING}  协议行为; - {@code REPORT_REJECTED}   争议; - {@code COMPLETED}  完成; - {@code REJECTED_AT_SUPPLY_WAREHOUSE}   收购被拒绝; - {@code CANCELLED}  取消.
 */
public enum V1OrderState {

    ORDER_STATE_UNSPECIFIED("ORDER_STATE_UNSPECIFIED"),
    ORDER_STATE_DATA_FILLING("ORDER_STATE_DATA_FILLING"),
    ORDER_STATE_READY_TO_SUPPLY("ORDER_STATE_READY_TO_SUPPLY"),
    ORDER_STATE_ACCEPTED_AT_SUPPLY_WAREHOUSE("ORDER_STATE_ACCEPTED_AT_SUPPLY_WAREHOUSE"),
    ORDER_STATE_IN_TRANSIT("ORDER_STATE_IN_TRANSIT"),
    ORDER_STATE_ACCEPTANCE_AT_STORAGE_WAREHOUSE("ORDER_STATE_ACCEPTANCE_AT_STORAGE_WAREHOUSE"),
    ORDER_STATE_REPORTS_CONFIRMATION_AWAITING("ORDER_STATE_REPORTS_CONFIRMATION_AWAITING"),
    ORDER_STATE_REPORT_REJECTED("ORDER_STATE_REPORT_REJECTED"),
    ORDER_STATE_COMPLETED("ORDER_STATE_COMPLETED"),
    ORDER_STATE_REJECTED_AT_SUPPLY_WAREHOUSE("ORDER_STATE_REJECTED_AT_SUPPLY_WAREHOUSE"),
    ORDER_STATE_CANCELLED("ORDER_STATE_CANCELLED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1OrderState(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1OrderState fromValue(String value) {
        for (V1OrderState candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
