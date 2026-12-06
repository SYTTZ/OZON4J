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
public class Cargoesv1CargoesTransportBindRequestTransportCargoBind {

    /**
     * 卡车的标识符.
     */
    @JsonProperty("cargo_ids")
    private List<Long> cargoIds;

    /**
     * 交通货物位置的标识符.
     */
    @JsonProperty("transport_cargo_id")
    private Long transportCargoId;
}
