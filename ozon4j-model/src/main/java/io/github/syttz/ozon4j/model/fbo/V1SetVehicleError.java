package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum V1SetVehicleError {

    SET_VEHICLE_ERROR_UNSPECIFIED("SET_VEHICLE_ERROR_UNSPECIFIED"),
    SET_VEHICLE_ERROR_INVALID_ORDER_STATE("SET_VEHICLE_ERROR_INVALID_ORDER_STATE"),
    SET_VEHICLE_ERROR_VEHICLE_NOT_REQUIRED("SET_VEHICLE_ERROR_VEHICLE_NOT_REQUIRED"),
    SET_VEHICLE_ERROR_ORDER_NOT_BELONG_CONTRACTOR("SET_VEHICLE_ERROR_ORDER_NOT_BELONG_CONTRACTOR"),
    SET_VEHICLE_ERROR_ORDER_NOT_BELONG_COMPANY("SET_VEHICLE_ERROR_ORDER_NOT_BELONG_COMPANY");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1SetVehicleError(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1SetVehicleError fromValue(String value) {
        for (V1SetVehicleError candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
