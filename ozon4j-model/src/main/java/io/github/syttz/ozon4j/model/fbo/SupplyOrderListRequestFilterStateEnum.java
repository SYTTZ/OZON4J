package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum SupplyOrderListRequestFilterStateEnum {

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

    SupplyOrderListRequestFilterStateEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static SupplyOrderListRequestFilterStateEnum fromValue(String value) {
        for (SupplyOrderListRequestFilterStateEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
