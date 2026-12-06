package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 交货时间的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplyOrderDetailsResponseTimeslotValue {

    @JsonProperty("timeslot")
    private TimeslotValueTimeslot timeslot;

    @JsonProperty("timezone_info")
    private ValueTimezoneInfo timezoneInfo;
}
