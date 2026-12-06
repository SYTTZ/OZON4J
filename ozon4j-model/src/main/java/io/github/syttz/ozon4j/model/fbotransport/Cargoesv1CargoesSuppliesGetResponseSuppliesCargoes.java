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
public class Cargoesv1CargoesSuppliesGetResponseSuppliesCargoes {

    /**
     * 供应组件的标识符.
     */
    @JsonProperty("bundle_id")
    private String bundleId;

    /**
     * 没有与交通运输货物站相关的货物站.
     */
    @JsonProperty("cargoes_without_transport_cargoes")
    private List<Cargoesv1CargoesSuppliesGetResponseSuppliesCargoesCargoesWithoutTransportCargoes> cargoesWithoutTransportCargoes;

    /**
     * 供货单标识符.
     */
    @JsonProperty("supply_id")
    private Long supplyId;

    /**
     * 运输货物列表.
     */
    @JsonProperty("transport_cargoes")
    private List<Cargoesv1CargoesSuppliesGetResponseSuppliesCargoesTransportCargoes> transportCargoes;
}
