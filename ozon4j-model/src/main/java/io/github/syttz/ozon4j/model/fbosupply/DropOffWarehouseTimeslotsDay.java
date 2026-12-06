package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DropOffWarehouseTimeslotsDay {

    /**
     * 时间表的日期.
     */
    @JsonProperty("date_in_timezone")
    private String dateInTimezone;

    /**
     * 时间段.
     */
    @JsonProperty("timeslots")
    private List<DropOffWarehouseTimeslotsDayTimeslot> timeslots;
}
