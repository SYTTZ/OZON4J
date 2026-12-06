package io.github.syttz.ozon4j.model.draftdirect;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum V1FbpDraftDirectTimeslotEditResponseReserveFailureType {

    RESERVE_FAILURE_TYPE_UNSPECIFIED("RESERVE_FAILURE_TYPE_UNSPECIFIED"),
    REQUEST_VALIDATION("REQUEST_VALIDATION"),
    INVALID_RESERVE("INVALID_RESERVE"),
    LOGISTICS_REASON("LOGISTICS_REASON"),
    SCHEDULE_REASON("SCHEDULE_REASON"),
    NO_CAPACITY("NO_CAPACITY");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1FbpDraftDirectTimeslotEditResponseReserveFailureType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1FbpDraftDirectTimeslotEditResponseReserveFailureType fromValue(String value) {
        for (V1FbpDraftDirectTimeslotEditResponseReserveFailureType candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
