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
public class Supplyorderv1SupplyOrderActAcceptRequest {

    /**
     * 通过 [/v1/supply-order/act/summary/get] (#operation/SupplyOrderActSummaryGet) 或 [/v1/supply-order/act/product/get] (#operation/SupplyOrderActProductGet) 进行的方法来识别.
     */
    @JsonProperty("act_id")
    private Long actId;
}
