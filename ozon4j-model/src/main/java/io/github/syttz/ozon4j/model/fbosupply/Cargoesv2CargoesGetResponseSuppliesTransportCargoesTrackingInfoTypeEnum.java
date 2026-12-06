package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * 交通运输货物位置的跟踪类型: - {@code UNSPECIFIED} 未确定; - {@code EXPECTED_ARRIVAL} 计划发货日期; - {@code ACTUAL_ARRIVAL} 实际发货日期.
 */
public enum Cargoesv2CargoesGetResponseSuppliesTransportCargoesTrackingInfoTypeEnum {

    UNSPECIFIED("UNSPECIFIED"),
    EXPECTED_ARRIVAL("EXPECTED_ARRIVAL"),
    ACTUAL_ARRIVAL("ACTUAL_ARRIVAL");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    Cargoesv2CargoesGetResponseSuppliesTransportCargoesTrackingInfoTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Cargoesv2CargoesGetResponseSuppliesTransportCargoesTrackingInfoTypeEnum fromValue(String value) {
        for (Cargoesv2CargoesGetResponseSuppliesTransportCargoesTrackingInfoTypeEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
