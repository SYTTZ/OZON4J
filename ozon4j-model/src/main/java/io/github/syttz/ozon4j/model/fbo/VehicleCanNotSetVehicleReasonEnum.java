package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum VehicleCanNotSetVehicleReasonEnum {

    UNSPECIFIED("UNSPECIFIED"),
    INVALID_ORDER_STATE("INVALID_ORDER_STATE"),
    VEHICLE_NOT_REQUIRED("VEHICLE_NOT_REQUIRED"),
    ORDER_DOES_NOT_BELONG_TO_COMPANY("ORDER_DOES_NOT_BELONG_TO_COMPANY"),
    UNDEFINED("UNDEFINED");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    VehicleCanNotSetVehicleReasonEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static VehicleCanNotSetVehicleReasonEnum fromValue(String value) {
        for (VehicleCanNotSetVehicleReasonEnum candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
