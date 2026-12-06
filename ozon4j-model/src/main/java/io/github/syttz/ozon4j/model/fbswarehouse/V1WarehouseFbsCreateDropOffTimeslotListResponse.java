package io.github.syttz.ozon4j.model.fbswarehouse;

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
public class V1WarehouseFbsCreateDropOffTimeslotListResponse {

    /**
     * 时间表.
     */
    @JsonProperty("timeslots")
    private List<V1WarehouseFbsCreateDropOffTimeslotListResponseTimeslot> timeslots;
}
