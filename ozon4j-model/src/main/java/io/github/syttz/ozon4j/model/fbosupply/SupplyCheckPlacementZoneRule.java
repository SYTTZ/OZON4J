package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 货物分销规则在货物位置按放置区.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplyCheckPlacementZoneRule {

    /**
     * 货物量.
     */
    @JsonProperty("count_cargoes_all")
    private Integer countCargoesAll;

    /**
     * 货物位置数量,分别按位置区分开.
     */
    @JsonProperty("count_cargoes_with_mono_placement_zone")
    private Integer countCargoesWithMonoPlacementZone;

    /**
     * 如果规则适用于当前的供应，则为 {@code true}
     */
    @JsonProperty("is_applicable")
    private Boolean isApplicable;

    /**
     * 如果在所有货物场所的货物均按放置区分开，则为 {@code true}
     */
    @JsonProperty("satisfied")
    private Boolean satisfied;
}
