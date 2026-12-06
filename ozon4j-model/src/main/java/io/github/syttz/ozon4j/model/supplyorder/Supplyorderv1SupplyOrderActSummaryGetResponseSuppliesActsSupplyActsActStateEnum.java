package io.github.syttz.ozon4j.model.supplyorder;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 章程的状态: - {@code UNSPECIFIED} 未确定; - {@code AWAITING_APPROVAL_BY_SELLER} 等待卖家同意; - {@code REJECT_BY_SELLER} 被卖家拒绝; - {@code AGREEMENT_WITH_SELLER} 被卖家同意; - {@code ACCEPTED} 达成.
 */
public enum Supplyorderv1SupplyOrderActSummaryGetResponseSuppliesActsSupplyActsActStateEnum {

    UNSPECIFIED("UNSPECIFIED"),
    AWAITING_APPROVAL_BY_SELLER("AWAITING_APPROVAL_BY_SELLER"),
    REJECT_BY_SELLER("REJECT_BY_SELLER"),
    AGREEMENT_WITH_SELLER("AGREEMENT_WITH_SELLER"),
    ACCEPTED("ACCEPTED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Supplyorderv1SupplyOrderActSummaryGetResponseSuppliesActsSupplyActsActStateEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Supplyorderv1SupplyOrderActSummaryGetResponseSuppliesActsSupplyActsActStateEnum fromValue(String value) {
        for (Supplyorderv1SupplyOrderActSummaryGetResponseSuppliesActsSupplyActsActStateEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
