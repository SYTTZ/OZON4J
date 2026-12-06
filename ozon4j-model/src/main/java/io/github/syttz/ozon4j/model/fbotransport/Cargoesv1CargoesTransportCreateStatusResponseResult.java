package io.github.syttz.ozon4j.model.fbotransport;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 建立的交通运输站.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Cargoesv1CargoesTransportCreateStatusResponseResult {

    /**
     * 关于建立的交通运输货物站的信息.
     */
    @JsonProperty("transport_cargoes")
    private List<Cargoesv1CargoesTransportCreateStatusResponseResultTransportCargoes> transportCargoes;
}
