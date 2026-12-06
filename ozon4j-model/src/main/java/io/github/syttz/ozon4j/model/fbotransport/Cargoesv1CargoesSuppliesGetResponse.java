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
public class Cargoesv1CargoesSuppliesGetResponse {

    /**
     * 没有找到的货物.
     */
    @JsonProperty("not_found_supply_ids")
    private List<Long> notFoundSupplyIds;

    /**
     * 关于货物交货的信息.
     */
    @JsonProperty("supplies_cargoes")
    private List<Cargoesv1CargoesSuppliesGetResponseSuppliesCargoes> suppliesCargoes;
}
