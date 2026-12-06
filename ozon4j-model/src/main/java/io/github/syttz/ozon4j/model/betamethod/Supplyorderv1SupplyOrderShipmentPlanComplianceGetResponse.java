package io.github.syttz.ozon4j.model.betamethod;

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
public class Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponse {

    /**
     * 发货计划的执行率.
     */
    @JsonProperty("compliance_rate_percent")
    private Integer complianceRatePercent;

    /**
     * 计划执行率的日期.
     */
    @JsonProperty("interval_days")
    private Integer intervalDays;

    /**
     * 如果计划执行率低于这个值,则应使用{@code restrictions}参数的限制.
     */
    @JsonProperty("min_compliance_percent")
    private Integer minCompliancePercent;

    @JsonProperty("rate_details")
    private Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponseRateDetails rateDetails;

    @JsonProperty("restrictions")
    private Supplyorderv1SupplyOrderShipmentPlanComplianceGetResponseRestrictions restrictions;
}
