package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 限制供应的商品数量.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponseRestrictionsMaxTotalQuantityToSupply {

    @JsonProperty("applicability")
    private Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponseRestrictionsMaxTotalQuantityToSupplyApplicabilityEnum applicability;

    /**
     * 货运单元数量可供集群运输.
     */
    @JsonProperty("limit")
    private Long limit;
}
