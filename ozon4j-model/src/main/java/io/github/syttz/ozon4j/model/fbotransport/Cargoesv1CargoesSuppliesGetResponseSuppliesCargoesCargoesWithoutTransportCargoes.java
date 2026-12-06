package io.github.syttz.ozon4j.model.fbotransport;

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
public class Cargoesv1CargoesSuppliesGetResponseSuppliesCargoesCargoesWithoutTransportCargoes {

    /**
     * 货物位置的字符号.
     */
    @JsonProperty("barcode")
    private String barcode;

    /**
     * 货物位置的组合标识符.
     */
    @JsonProperty("bundle_id")
    private String bundleId;

    /**
     * 货物位置标识符.
     */
    @JsonProperty("cargo_id")
    private Long cargoId;
}
