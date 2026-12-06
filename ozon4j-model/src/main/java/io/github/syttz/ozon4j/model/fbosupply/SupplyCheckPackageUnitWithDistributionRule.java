package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 填充货物位置的规则.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplyCheckPackageUnitWithDistributionRule {

    /**
     * 总装备量.
     */
    @JsonProperty("count_all")
    private Integer countAll;

    /**
     * 填充的货物.
     */
    @JsonProperty("count_with_distribution")
    private Integer countWithDistribution;

    /**
     * 如果规则适用于当前的供应，则为 {@code true}
     */
    @JsonProperty("is_applicable")
    private Boolean isApplicable;

    /**
     * 如果规则是必须的当前供应，则为 {@code true}
     */
    @JsonProperty("is_required")
    private Boolean isRequired;

    /**
     * 如果列出了所有货物位置的组成，则为 {@code true}
     */
    @JsonProperty("satisfied")
    private Boolean satisfied;
}
