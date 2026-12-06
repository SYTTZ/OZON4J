package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 时间段的延迟限制.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponseRestrictionsTimeslotChange {

    @JsonProperty("applicability")
    private Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponseRestrictionsTimeslotChangeApplicabilityEnum applicability;

    /**
     * 时间段的变化量,可供供应.
     */
    @JsonProperty("change_limit")
    private Integer changeLimit;
}
