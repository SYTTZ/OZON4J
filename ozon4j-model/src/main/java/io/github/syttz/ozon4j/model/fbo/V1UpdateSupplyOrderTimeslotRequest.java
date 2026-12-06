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
public class V1UpdateSupplyOrderTimeslotRequest {

    /**
     * 供应申请的标识符.
     */
    @JsonProperty("supply_order_id")
    private Long supplyOrderId;

    @JsonProperty("timeslot")
    private V1SupplyOrderTimeslot timeslot;
}
