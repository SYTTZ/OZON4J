package io.github.syttz.ozon4j.model.fbosupply;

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
public class Cargoesv2CargoesGetResponseSupplies {

    /**
     * 商品组件的标识符.
     */
    @JsonProperty("bundle_id")
    private String bundleId;

    /**
     * 货物位.
     */
    @JsonProperty("cargoes")
    private List<Cargoesv2CargoesGetResponseSuppliesCargoes> cargoes;

    /**
     * 货物组合是货物.
     */
    @JsonProperty("cargoes_bundle_id")
    private String cargoesBundleId;

    @JsonProperty("limits")
    private Cargoesv2CargoesGetResponseSuppliesLimits limits;

    /**
     * 供货单标识符.
     */
    @JsonProperty("supply_id")
    private Long supplyId;

    /**
     * 交通运输货物位置信息.
     */
    @JsonProperty("transport_cargoes")
    private List<Cargoesv2CargoesGetResponseSuppliesTransportCargoes> transportCargoes;
}
