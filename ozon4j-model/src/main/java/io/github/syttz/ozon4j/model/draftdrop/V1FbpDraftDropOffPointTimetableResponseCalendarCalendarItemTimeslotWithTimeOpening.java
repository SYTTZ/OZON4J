package io.github.syttz.ozon4j.model.draftdrop;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 工作时间.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1FbpDraftDropOffPointTimetableResponseCalendarCalendarItemTimeslotWithTimeOpening {

    /**
     * 时间结束.
     */
    @JsonProperty("timeslot_end")
    private String timeslotEnd;

    /**
     * 时间开始时刻.
     */
    @JsonProperty("timeslot_start")
    private String timeslotStart;
}
