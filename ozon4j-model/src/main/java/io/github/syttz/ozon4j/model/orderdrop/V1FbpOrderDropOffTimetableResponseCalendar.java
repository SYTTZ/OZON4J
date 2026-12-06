package io.github.syttz.ozon4j.model.orderdrop;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1FbpOrderDropOffTimetableResponseCalendar {

    @JsonProperty("calendar_item")
    private V1FbpOrderDropOffTimetableResponseCalendarCalendarItem calendarItem;

    @JsonProperty("day_of_week")
    private io.github.syttz.ozon4j.model.draftdrop.V1DayOfWeek dayOfWeek;
}
