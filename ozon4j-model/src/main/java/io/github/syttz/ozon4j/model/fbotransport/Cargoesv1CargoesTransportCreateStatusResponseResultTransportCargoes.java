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
public class Cargoesv1CargoesTransportCreateStatusResponseResultTransportCargoes {

    /**
     * 交通货物位置的标识符.
     */
    @JsonProperty("id")
    private Long id;

    @JsonProperty("type")
    private Cargoesv1CargoesTransportCreateStatusResponseResultTransportCargoesTypeEnum type;
}
