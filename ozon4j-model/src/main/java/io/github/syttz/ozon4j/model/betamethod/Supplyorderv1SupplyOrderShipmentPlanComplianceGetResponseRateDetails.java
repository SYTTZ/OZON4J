package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于运送的货物信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponseRateDetails {

    /**
     * 销售者在产品的创建后增加的货物数量,包括在计算期内发货的货物数量.
     */
    @JsonProperty("max_total_quantity_sum")
    private Long maxTotalQuantitySum;

    /**
     * 计算期中出货的货物数量.
     */
    @JsonProperty("total_quantity_sum")
    private Long totalQuantitySum;
}
