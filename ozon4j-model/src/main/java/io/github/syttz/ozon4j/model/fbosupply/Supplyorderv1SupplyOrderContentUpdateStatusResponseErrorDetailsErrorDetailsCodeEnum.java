package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 错误代码: - {@code SHIPMENT_PLANNING_DISCIPLINE_CLUSTER_LIMIT_EXCEEDED} 超过了供应中的商品变更限制; - {@code SHIPMENT_PLANNING_DISCIPLINE_CLUSTER_BACKUP_SUPPLY_ALREADY_USED} 超过了供应的商品组合更新限制.
 */
public enum Supplyorderv1SupplyOrderContentUpdateStatusResponseErrorDetailsErrorDetailsCodeEnum {

    SHIPMENT_PLANNING_DISCIPLINE_CLUSTER_LIMIT_EXCEEDED("SHIPMENT_PLANNING_DISCIPLINE_CLUSTER_LIMIT_EXCEEDED"),
    SHIPMENT_PLANNING_DISCIPLINE_CLUSTER_BACKUP_SUPPLY_ALREADY_USED("SHIPMENT_PLANNING_DISCIPLINE_CLUSTER_BACKUP_SUPPLY_ALREADY_USED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Supplyorderv1SupplyOrderContentUpdateStatusResponseErrorDetailsErrorDetailsCodeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Supplyorderv1SupplyOrderContentUpdateStatusResponseErrorDetailsErrorDetailsCodeEnum fromValue(String value) {
        for (Supplyorderv1SupplyOrderContentUpdateStatusResponseErrorDetailsErrorDetailsCodeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
