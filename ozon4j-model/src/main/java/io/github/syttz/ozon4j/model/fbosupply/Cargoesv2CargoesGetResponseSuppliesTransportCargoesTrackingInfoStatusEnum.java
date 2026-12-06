package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 交通运输货物站的状态: - {@code UNSPECIFIED} 未确定; - {@code READY_TO_SUPPLY} 准备出货; - {@code REFUSED} 被拒绝; - {@code ON_WAREHOUSE} 在仓库; - {@code NOT_DELIVERED} 未交付; - {@code ON_POINT_SHIPMENT} 在出货点; - {@code ON_TRANSIT_WAREHOUSE} 在路上; - {@code LOST} 丢失; - {@code CREATED} 创建; - {@code CARGO_DISASSEMBLED} 被删除.
 */
public enum Cargoesv2CargoesGetResponseSuppliesTransportCargoesTrackingInfoStatusEnum {

    UNSPECIFIED("UNSPECIFIED"),
    READY_TO_SUPPLY("READY_TO_SUPPLY"),
    REFUSED("REFUSED"),
    ON_WAREHOUSE("ON_WAREHOUSE"),
    NOT_DELIVERED("NOT_DELIVERED"),
    ON_POINT_SHIPMENT("ON_POINT_SHIPMENT"),
    ON_TRANSIT_WAREHOUSE("ON_TRANSIT_WAREHOUSE"),
    LOST("LOST"),
    CREATED("CREATED"),
    CARGO_DISASSEMBLED("CARGO_DISASSEMBLED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Cargoesv2CargoesGetResponseSuppliesTransportCargoesTrackingInfoStatusEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Cargoesv2CargoesGetResponseSuppliesTransportCargoesTrackingInfoStatusEnum fromValue(String value) {
        for (Cargoesv2CargoesGetResponseSuppliesTransportCargoesTrackingInfoStatusEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
