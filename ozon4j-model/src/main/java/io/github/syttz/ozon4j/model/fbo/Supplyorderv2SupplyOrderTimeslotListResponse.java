package io.github.syttz.ozon4j.model.fbo;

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
public class Supplyorderv2SupplyOrderTimeslotListResponse {

    @JsonProperty("limit_exceeded")
    private Supplyorderv2SupplyOrderTimeslotListResponseLimitExceeded limitExceeded;

    @JsonProperty("timeslot_change_forbidden")
    private Supplyorderv2SupplyOrderTimeslotListResponseTimeslotChangeForbidden timeslotChangeForbidden;

    @JsonProperty("timeslots_info")
    private Supplyorderv2SupplyOrderTimeslotListResponseTimeslotsInfo timeslotsInfo;
}
