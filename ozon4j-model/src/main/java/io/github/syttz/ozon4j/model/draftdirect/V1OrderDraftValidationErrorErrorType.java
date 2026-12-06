package io.github.syttz.ozon4j.model.draftdirect;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum V1OrderDraftValidationErrorErrorType {

    ERROR_TYPE_UNSPECIFIED("ERROR_TYPE_UNSPECIFIED"),
    ORDER_DRAFT_LOCKED("ORDER_DRAFT_LOCKED"),
    DELIVERY_DRIVER_NAME_LENGTH_MAXIMUM_REACHED("DELIVERY_DRIVER_NAME_LENGTH_MAXIMUM_REACHED"),
    DELIVERY_VEHICLE_GENRE_LENGTH_MAXIMUM_REACHED("DELIVERY_VEHICLE_GENRE_LENGTH_MAXIMUM_REACHED"),
    DELIVERY_VEHICLE_REGISTRATION_PLATE_LENGTH_MAXIMUM_REACHED("DELIVERY_VEHICLE_REGISTRATION_PLATE_LENGTH_MAXIMUM_REACHED"),
    DELIVERY_TPL_NAME_LENGTH_MAXIMUM_REACHED("DELIVERY_TPL_NAME_LENGTH_MAXIMUM_REACHED"),
    DELIVERY_TRACKING_NUMBER_LENGTH_MAXIMUM_REACHED("DELIVERY_TRACKING_NUMBER_LENGTH_MAXIMUM_REACHED"),
    DELIVERY_DRIVER_NAME_EMPTY("DELIVERY_DRIVER_NAME_EMPTY"),
    DELIVERY_VEHICLE_GENRE_EMPTY("DELIVERY_VEHICLE_GENRE_EMPTY"),
    DELIVERY_VEHICLE_REGISTRATION_PLATE_EMPTY("DELIVERY_VEHICLE_REGISTRATION_PLATE_EMPTY"),
    DELIVERY_TPL_NAME_EMPTY("DELIVERY_TPL_NAME_EMPTY"),
    DELIVERY_TRACKING_NUMBER_EMPTY("DELIVERY_TRACKING_NUMBER_EMPTY"),
    INVALID_BUSINESS_FLOW("INVALID_BUSINESS_FLOW"),
    SUPPLY_TYPE_NOT_SUPPORTED("SUPPLY_TYPE_NOT_SUPPORTED"),
    INVALID_STATE("INVALID_STATE");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1OrderDraftValidationErrorErrorType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1OrderDraftValidationErrorErrorType fromValue(String value) {
        for (V1OrderDraftValidationErrorErrorType candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
