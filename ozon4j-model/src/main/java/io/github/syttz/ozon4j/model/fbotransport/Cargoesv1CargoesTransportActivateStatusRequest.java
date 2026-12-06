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
public class Cargoesv1CargoesTransportActivateStatusRequest {

    /**
     * 运行标识符是从 [/v1/cargoes/transport/activate](#operation/CargoesTransportActivate) 方法中使用的.
     */
    @JsonProperty("operation_id")
    private String operationId;
}
