package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 货物和货物数量.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Cargoesv2CargoesGetResponseSuppliesLimits {

    /**
     * 尽量多的盒子.
     */
    @JsonProperty("max_box_count")
    private Integer maxBoxCount;

    /**
     * 盒子里最多的货物.
     */
    @JsonProperty("max_box_sku_count")
    private Integer maxBoxSkuCount;

    /**
     * 子最大数量.
     */
    @JsonProperty("max_pallet_count")
    private Integer maxPalletCount;

    /**
     * 交通运输的最大数量.
     */
    @JsonProperty("max_transport_pallet_count")
    private Integer maxTransportPalletCount;
}
