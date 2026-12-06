package io.github.syttz.ozon4j.model.fbo;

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
public class V1GetSupplyOrderTimeslotsResponse {

    /**
     * 交货时间.
     */
    @JsonProperty("timeslots")
    private List<V1SupplyOrderTimeslot> timeslots;

    /**
     * 时间带.
     */
    @JsonProperty("timezone")
    private List<V1Timezone> timezone;
}
