package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 时间段的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplyOrderGetResponseTimeslotTZ {

    @JsonProperty("timeslot")
    private TimeslotTZTimeslot timeslot;

    @JsonProperty("timezone_info")
    private TimeslotTZTimezoneInfo timezoneInfo;
}
