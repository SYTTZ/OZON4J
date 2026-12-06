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
public class Cargoesv1CargoesLabelTransportByOrderStatusRequest {

    /**
     * 运行标识符是从 [/v1/cargoes/label/transport-by-order/create](#operation/CargoesLabelTransportByOrderCreate) 的方法.
     */
    @JsonProperty("operation_id")
    private String operationId;
}
