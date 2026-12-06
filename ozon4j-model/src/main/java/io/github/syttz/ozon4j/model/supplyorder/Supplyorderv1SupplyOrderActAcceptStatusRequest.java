package io.github.syttz.ozon4j.model.supplyorder;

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
public class Supplyorderv1SupplyOrderActAcceptStatusRequest {

    /**
     * 操作标识符来自 [/v1/supply-order/act/accept](#operation/SupplyOrderActAccept).
     */
    @JsonProperty("operation_id")
    private String operationId;
}
