package io.github.syttz.ozon4j.model.deliveryfbp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 供应间隔的细节.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class DirectDetailsTimeslotDetails {

    @JsonProperty("timeslot")
    private V1fbpTimeslot timeslot;

    /**
     * 预订时间间隔的标识符.
     */
    @JsonProperty("timeslot_reservation_id")
    private String timeslotReservationId;
}
