package io.github.syttz.ozon4j.model.fbotransport;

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
public class Cargoesv1CargoesSuppliesGetResponseSuppliesCargoesTransportCargoes {

    /**
     * 货物位置的组合标识符.
     */
    @JsonProperty("bundle_id")
    private String bundleId;

    /**
     * 货物在运输货物中.
     */
    @JsonProperty("cargoes")
    private List<Cargoesv1CargoesSuppliesGetResponseSuppliesCargoesTransportCargoesCargoes> cargoes;

    /**
     * 交通货物位置的标识符.
     */
    @JsonProperty("transport_cargo_id")
    private Long transportCargoId;

    @JsonProperty("type")
    private Cargoesv1CargoesSuppliesGetResponseSuppliesCargoesTransportCargoesTypeEnum type;
}
