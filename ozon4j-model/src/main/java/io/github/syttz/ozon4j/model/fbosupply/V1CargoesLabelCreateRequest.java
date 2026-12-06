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
public class V1CargoesLabelCreateRequest {

    /**
     * 关于货物位置的信息.
     */
    @JsonProperty("cargoes")
    private List<V1CargoesLabelCreateRequestCargo> cargoes;

    /**
     * 供货单标识符.
     */
    @JsonProperty("supply_id")
    private Long supplyId;
}
