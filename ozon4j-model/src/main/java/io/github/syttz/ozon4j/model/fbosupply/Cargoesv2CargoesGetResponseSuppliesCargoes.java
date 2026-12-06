package io.github.syttz.ozon4j.model.fbosupply;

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
public class Cargoesv2CargoesGetResponseSuppliesCargoes {

    /**
     * 商品组件的标识符.
     */
    @JsonProperty("bundle_id")
    private String bundleId;

    /**
     * 货物位置标识符.
     */
    @JsonProperty("cargo_id")
    private Long cargoId;

    @JsonProperty("content_type")
    private Cargoesv2CargoesGetResponseSuppliesCargoesContentTypeEnum contentType;

    @JsonProperty("placement_zone_type")
    private Cargoesv2CargoesGetResponseSuppliesCargoesPlacementZoneTypeEnum placementZoneType;

    @JsonProperty("tracking_info")
    private Cargoesv2CargoesGetResponseSuppliesCargoesTrackingInfo trackingInfo;

    /**
     * 交通货物位置的标识符.
     */
    @JsonProperty("transport_cargo_id")
    private Long transportCargoId;

    @JsonProperty("type")
    private Cargoesv2CargoesGetResponseSuppliesCargoesTypeEnum type;
}
