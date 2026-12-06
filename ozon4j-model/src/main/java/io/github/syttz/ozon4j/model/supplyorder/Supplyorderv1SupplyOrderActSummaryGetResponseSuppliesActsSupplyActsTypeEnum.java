package io.github.syttz.ozon4j.model.supplyorder;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 文件类型: - {@code UNSPECIFIED} 未确定; - {@code ACCEPTANCE} 接收行为; - {@code DEFECT} 婚姻行为; - {@code SURPLUS} 过剩行为; - {@code SHORTCOMING} 缺失行为.
 */
public enum Supplyorderv1SupplyOrderActSummaryGetResponseSuppliesActsSupplyActsTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    ACCEPTANCE("ACCEPTANCE"),
    DEFECT("DEFECT"),
    SURPLUS("SURPLUS"),
    SHORTCOMING("SHORTCOMING");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Supplyorderv1SupplyOrderActSummaryGetResponseSuppliesActsSupplyActsTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Supplyorderv1SupplyOrderActSummaryGetResponseSuppliesActsSupplyActsTypeEnum fromValue(String value) {
        for (Supplyorderv1SupplyOrderActSummaryGetResponseSuppliesActsSupplyActsTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
