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
public class CargoesGetResponseSupply {

    /**
     * 商品组件的标识符.
     */
    @JsonProperty("bundle_id")
    private String bundleId;

    /**
     * 货物位.
     */
    @JsonProperty("cargoes")
    private List<SupplyCargoInfo> cargoes;

    /**
     * 供货单标识符.
     */
    @JsonProperty("supply_id")
    private Long supplyId;
}
