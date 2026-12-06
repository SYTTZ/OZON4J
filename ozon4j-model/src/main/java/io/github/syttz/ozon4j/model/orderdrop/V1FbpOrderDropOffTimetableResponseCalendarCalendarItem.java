package io.github.syttz.ozon4j.model.orderdrop;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 底部的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1FbpOrderDropOffTimetableResponseCalendarCalendarItem {

    @JsonProperty("break_hours")
    private V1FbpOrderDropOffTimetableResponseCalendarCalendarItemTimeslotWithTimeBreak breakHours;

    /**
     * 如果休息日，则为 {@code true}
     */
    @JsonProperty("is_holiday")
    private Boolean isHoliday;

    @JsonProperty("opening_hours")
    private V1FbpOrderDropOffTimetableResponseCalendarCalendarItemTimeslotWithTime openingHours;
}
