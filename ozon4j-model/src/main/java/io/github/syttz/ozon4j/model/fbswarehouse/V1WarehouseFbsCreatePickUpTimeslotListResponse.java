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
public class V1WarehouseFbsCreatePickUpTimeslotListResponse {

    /**
     * 支持接送的标志.
     */
    @JsonProperty("is_pickup_supported")
    private Boolean isPickupSupported;

    /**
     * 时间表.
     */
    @JsonProperty("timeslots")
    private List<V1WarehouseFbsCreatePickUpTimeslotListResponseTimeslot> timeslots;
}
