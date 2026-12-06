package io.github.syttz.ozon4j.model.fbosupply;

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
public class Cargoesv2CargoesDeleteStatusRequest {

    /**
     * 运行标识符从 [/v2/cargoes/delete](#operation/CargoesDeleteV2) 方法.
     */
    @JsonProperty("operation_id")
    private String operationId;
}
