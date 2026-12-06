package io.github.syttz.ozon4j.model.fbo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 供货单时间间隔信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Supplyorderv2SupplyOrderTimeslotListResponseTimeslotsInfo {

    @JsonProperty("limitations")
    private Supplyorderv2SupplyOrderTimeslotListResponseTimeslotsInfoLimitations limitations;

    /**
     * 交货时间的列表.
     */
    @JsonProperty("timeslots")
    private List<Supplyorderv2SupplyOrderTimeslotListResponseTimeslotsInfoTimeslots> timeslots;

    @JsonProperty("timezone")
    private Supplyorderv2SupplyOrderTimeslotListResponseTimeslotsInfoTimezone timezone;
}
