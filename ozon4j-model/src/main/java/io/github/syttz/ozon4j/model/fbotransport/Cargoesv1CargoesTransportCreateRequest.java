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
public class Cargoesv1CargoesTransportCreateRequest {

    /**
     * 输送标识符. 通过 [/v3/supply-order/get]#operation/SupplyOrderGet来获取参数值.
     */
    @JsonProperty("supply_id")
    private Long supplyId;

    /**
     * 按类型的运输货物排行量
     */
    @JsonProperty("transport_cargoes")
    private List<Cargoesv1CargoesTransportCreateRequestTransportCargoes> transportCargoes;
}
