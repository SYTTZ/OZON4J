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
public class Cargoesv2CargoesDeleteResponse {

    @JsonProperty("errors")
    private Cargoesv2CargoesDeleteResponseErrors errors;

    /**
     * 操作标识符. 通过 [/v2/cargoes/delete/status] 获取操作状态.
     */
    @JsonProperty("operation_id")
    private String operationId;
}
