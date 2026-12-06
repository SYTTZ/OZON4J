package io.github.syttz.ozon4j.model.deliveryfbp;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 交付类型: - {@code SUPPLY_TYPE_UNSPECIFIED} 未确定; - {@code DIRECT_BY_SELLER} 卖家的力量送到仓库; - {@code DIRECT_BY_TPL} 送到仓库由第三方运输公司; - {@code DROP_OFF} 送到点的落地; - {@code PICK_UP} 送到卖家的仓库.
 */
public enum DeliveryDetailsSupplyType {

    SUPPLY_TYPE_UNSPECIFIED("SUPPLY_TYPE_UNSPECIFIED"),
    DIRECT_BY_SELLER("DIRECT_BY_SELLER"),
    DIRECT_BY_TPL("DIRECT_BY_TPL"),
    DROP_OFF("DROP_OFF"),
    PICK_UP("PICK_UP");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    DeliveryDetailsSupplyType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DeliveryDetailsSupplyType fromValue(String value) {
        for (DeliveryDetailsSupplyType candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
