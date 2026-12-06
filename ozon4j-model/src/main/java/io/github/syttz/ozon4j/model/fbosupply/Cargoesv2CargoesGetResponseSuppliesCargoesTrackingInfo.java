package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 查看货物位置.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Cargoesv2CargoesGetResponseSuppliesCargoesTrackingInfo {

    @JsonProperty("arrival_at")
    private Cargoesv2CargoesGetResponseSuppliesCargoesTrackingInfoArrivalAt arrivalAt;

    @JsonProperty("status")
    private Cargoesv2CargoesGetResponseSuppliesCargoesTrackingInfoStatusEnum status;

    @JsonProperty("type")
    private Cargoesv2CargoesGetResponseSuppliesCargoesTrackingInfoTypeEnum type;
}
