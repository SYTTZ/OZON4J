package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 追踪交通运输货物.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Cargoesv2CargoesGetResponseSuppliesTransportCargoesTrackingInfo {

    @JsonProperty("arrival_at")
    private Cargoesv2CargoesGetResponseSuppliesTransportCargoesTrackingInfoArrivalAt arrivalAt;

    @JsonProperty("status")
    private Cargoesv2CargoesGetResponseSuppliesTransportCargoesTrackingInfoStatusEnum status;

    @JsonProperty("type")
    private Cargoesv2CargoesGetResponseSuppliesTransportCargoesTrackingInfoTypeEnum type;
}
