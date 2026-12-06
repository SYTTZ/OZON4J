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
public class Supplyorderv1SupplyOrderActSummaryGetRequest {

    /**
     * 通过 [/v3/supply-order/list] (#operation/SupplyOrderList) 方式的供应申请标识符.
     */
    @JsonProperty("order_id")
    private Long orderId;
}
