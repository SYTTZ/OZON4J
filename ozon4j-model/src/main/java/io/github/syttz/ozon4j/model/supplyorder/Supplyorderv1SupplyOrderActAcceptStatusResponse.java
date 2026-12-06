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
public class Supplyorderv1SupplyOrderActAcceptStatusResponse {

    @JsonProperty("status")
    private Supplyorderv1SupplyOrderActAcceptStatusResponseStatusEnum status;

    /**
     * 错误的原因.
     */
    @JsonProperty("error_message")
    private String errorMessage;
}
