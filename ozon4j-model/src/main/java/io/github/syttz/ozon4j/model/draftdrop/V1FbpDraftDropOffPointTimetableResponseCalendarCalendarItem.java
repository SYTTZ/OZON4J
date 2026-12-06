package io.github.syttz.ozon4j.model.draftdrop;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 工作时间表.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1FbpDraftDropOffPointTimetableResponseCalendarCalendarItem {

    @JsonProperty("break_hours")
    private V1FbpDraftDropOffPointTimetableResponseCalendarCalendarItemTimeslotWithTime breakHours;

    /**
     * 如果节日，则为 {@code true}
     */
    @JsonProperty("is_holiday")
    private Boolean isHoliday;

    @JsonProperty("opening_hours")
    private V1FbpDraftDropOffPointTimetableResponseCalendarCalendarItemTimeslotWithTimeOpening openingHours;
}
