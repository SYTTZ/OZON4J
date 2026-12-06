package io.github.syttz.ozon4j.model.fbotransport;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 以下字段组至少提供一组：`cargoes_unbind_transport_cargoes`；`transport_cargo_bind`。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Cargoesv1CargoesTransportBindRequest {

    /**
     * 需要解锁的货物位置标识符.
     */
    @JsonProperty("cargoes_unbind_transport_cargoes")
    private List<Long> cargoesUnbindTransportCargoes;

    /**
     * 输送标识符. 通过 [/v3/supply-order/get]#operation/SupplyOrderGet来获取参数值.
     */
    @JsonProperty("supply_id")
    private Long supplyId;

    /**
     * 需要连接的货物位置和运输货物位置的识别符.
     */
    @JsonProperty("transport_cargo_bind")
    private List<Cargoesv1CargoesTransportBindRequestTransportCargoBind> transportCargoBind;
}
