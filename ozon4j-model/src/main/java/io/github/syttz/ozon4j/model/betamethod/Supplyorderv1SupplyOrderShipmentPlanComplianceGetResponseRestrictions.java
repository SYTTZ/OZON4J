package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 限制信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponseRestrictions {

    /**
     * 如果限制有效，则为 {@code true}
     */
    @JsonProperty("is_restriction_active")
    private Boolean isRestrictionActive;

    @JsonProperty("max_total_quantity_to_supply")
    private Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponseRestrictionsMaxTotalQuantityToSupply maxTotalQuantityToSupply;

    @JsonProperty("timeslot_change")
    private Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponseRestrictionsTimeslotChange timeslotChange;
}
