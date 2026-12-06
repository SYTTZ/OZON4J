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
public class V1CargoesLabelCreateResponse {

    /**
     * 操作标识符.
     */
    @JsonProperty("operation_id")
    private String operationId;

    @JsonProperty("errors")
    private V1CargoesLabelCreateErrors errors;
}
