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
public class Cargoesv1CargoesTransportCreateRequestTransportCargoes {

    /**
     * 运输货物的数量.
     *
     * 取值范围：最大值 40。
     */
    @JsonProperty("count")
    private Integer count;

    @JsonProperty("type")
    private Cargoesv1CargoesTransportCreateRequestTransportCargoesTypeEnum type;
}
