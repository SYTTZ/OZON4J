package io.github.syttz.ozon4j.model.orderdrop;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 工作时间信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1FbpOrderDropOffTimetableResponseCalendarCalendarItemTimeslotWithTime {

    /**
     * 时间开始了.
     */
    @JsonProperty("timeslot_end")
    private String timeslotEnd;

    /**
     * 时间结束.
     */
    @JsonProperty("timeslot_start")
    private String timeslotStart;
}
