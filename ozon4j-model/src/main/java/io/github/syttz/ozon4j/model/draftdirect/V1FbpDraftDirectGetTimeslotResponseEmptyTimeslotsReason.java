package io.github.syttz.ozon4j.model.draftdirect;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum V1FbpDraftDirectGetTimeslotResponseEmptyTimeslotsReason {

    EMPTY_TIMESLOTS_REASON_UNSPECIFIED("EMPTY_TIMESLOTS_REASON_UNSPECIFIED"),
    LOGISTICS_UNKNOWN("LOGISTICS_UNKNOWN"),
    NO_ROUTE("NO_ROUTE"),
    NO_ROUTE_SCHEDULES("NO_ROUTE_SCHEDULES"),
    NO_LOGISTICS_CAPACITY("NO_LOGISTICS_CAPACITY"),
    SCHEDULE_UNKNOWN("SCHEDULE_UNKNOWN"),
    NOT_ENOUGH_CAPACITY("NOT_ENOUGH_CAPACITY"),
    NOT_ENOUGH_TRUCKS("NOT_ENOUGH_TRUCKS"),
    LIMITS_NOT_AVAILABLE("LIMITS_NOT_AVAILABLE"),
    CROSS_DOCK_RESERVE_MISSING("CROSS_DOCK_RESERVE_MISSING"),
    SCHEDULE_RESERVE_MISSING("SCHEDULE_RESERVE_MISSING");

    /** 文档中声明的原始取值，序列化时会原样写出。 */
    @JsonValue
    private final String value;

    V1FbpDraftDirectGetTimeslotResponseEmptyTimeslotsReason(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @JsonCreator
    public static V1FbpDraftDirectGetTimeslotResponseEmptyTimeslotsReason fromValue(String value) {
        for (V1FbpDraftDirectGetTimeslotResponseEmptyTimeslotsReason candidate : values()) {
            if (candidate.value.equals(value)) {
                return candidate;
            }
        }
        return null;
    }
}
