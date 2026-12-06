package io.github.syttz.ozon4j.model.cancelreason;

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
public class V1CancelReasonListByOrderRequest {

    /**
     * 订单号码.
     */
    @JsonProperty("order_number")
    private String orderNumber;
}
