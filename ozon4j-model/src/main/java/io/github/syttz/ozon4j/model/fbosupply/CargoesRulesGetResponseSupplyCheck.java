package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 填充货物规则的检查表.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class CargoesRulesGetResponseSupplyCheck {

    @JsonProperty("cargoes_presents_rule")
    private SupplyCheckCargoesPresentRule cargoesPresentsRule;

    @JsonProperty("edit_deadline_expire_rule")
    private SupplyCheckEditDeadlineExpireRule editDeadlineExpireRule;

    @JsonProperty("expire_dates_presented_rule")
    private SupplyCheckExpireDatePresentedRule expireDatesPresentedRule;

    @JsonProperty("is_valid_distribution_rule")
    private SupplyCheckIsValidDistributionRule isValidDistributionRule;

    @JsonProperty("package_units_with_distribution_rule")
    private SupplyCheckPackageUnitWithDistributionRule packageUnitsWithDistributionRule;

    @JsonProperty("placement_zones_rule")
    private SupplyCheckPlacementZoneRule placementZonesRule;

    /**
     * 供货单标识符.
     */
    @JsonProperty("supply_id")
    private Long supplyId;
}
