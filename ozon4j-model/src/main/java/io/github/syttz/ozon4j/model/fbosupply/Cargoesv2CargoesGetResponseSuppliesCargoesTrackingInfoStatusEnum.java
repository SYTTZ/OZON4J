package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 货物位置的状态: - {@code UNSPECIFIED} 未确定; - {@code READY_TO_SUPPLY} 准备出货; - {@code REFUSED} 被拒绝; - {@code ON_WAREHOUSE} 在仓库; - {@code NOT_DELIVERED} 未交付; - {@code ACCEPTING} 接收; - {@code PROCESSED} 处理; - {@code ON_POINT_SHIPMENT} 出货地点; - {@code ON_TRANSIT_WAREHOUSE} 在路上; - {@code LOST} 丢失; - {@code CREATED} 创建; - {@code DELETED} 被删除; - {@code DECLARED_IN_TRANSPORT_CARGO} 在运输中被申报.
 */
public enum Cargoesv2CargoesGetResponseSuppliesCargoesTrackingInfoStatusEnum {

    UNSPECIFIED("UNSPECIFIED"),
    READY_TO_SUPPLY("READY_TO_SUPPLY"),
    REFUSED("REFUSED"),
    ON_WAREHOUSE("ON_WAREHOUSE"),
    NOT_DELIVERED("NOT_DELIVERED"),
    ACCEPTING("ACCEPTING"),
    PROCESSED("PROCESSED"),
    ON_POINT_SHIPMENT("ON_POINT_SHIPMENT"),
    ON_TRANSIT_WAREHOUSE("ON_TRANSIT_WAREHOUSE"),
    LOST("LOST"),
    CREATED("CREATED"),
    DELETED("DELETED"),
    DECLARED_IN_TRANSPORT_CARGO("DECLARED_IN_TRANSPORT_CARGO");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Cargoesv2CargoesGetResponseSuppliesCargoesTrackingInfoStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Cargoesv2CargoesGetResponseSuppliesCargoesTrackingInfoStatusEnum fromValue(String value) {
        for (Cargoesv2CargoesGetResponseSuppliesCargoesTrackingInfoStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
