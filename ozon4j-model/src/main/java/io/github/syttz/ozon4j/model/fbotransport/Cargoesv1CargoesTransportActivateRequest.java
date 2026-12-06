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
public class Cargoesv1CargoesTransportActivateRequest {

    /**
     * 要加入交通负载座位，请传 {@code true}
     */
    @JsonProperty("is_transport")
    private Boolean isTransport;

    /**
     * 输送标识符. 通过 [/v3/supply-order/get]#operation/SupplyOrderGet来获取参数值.
     */
    @JsonProperty("supply_id")
    private Long supplyId;
}
