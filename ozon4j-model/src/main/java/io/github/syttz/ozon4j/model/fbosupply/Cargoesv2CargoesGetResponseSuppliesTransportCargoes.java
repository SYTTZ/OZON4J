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
public class Cargoesv2CargoesGetResponseSuppliesTransportCargoes {

    /**
     * 运输货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物货物
     */
    @JsonProperty("box_count")
    private Integer boxCount;

    /**
     * 交通货物站的商品组合标识符.
     */
    @JsonProperty("summary_bundle_id")
    private String summaryBundleId;

    @JsonProperty("tracking_info")
    private Cargoesv2CargoesGetResponseSuppliesTransportCargoesTrackingInfo trackingInfo;

    /**
     * 交通货物位置的标识符.
     */
    @JsonProperty("transport_cargo_id")
    private Long transportCargoId;

    @JsonProperty("type")
    private Cargoesv2CargoesGetResponseSuppliesTransportCargoesTypeEnum type;
}
