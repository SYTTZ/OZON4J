package io.github.syttz.ozon4j.model.fbosupply;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 货物位置指定的规则.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SupplyCheckCargoesPresentRule {

    /**
     * 每个类型的货物量.
     */
    @JsonProperty("cargo_count_per_type")
    private List<CargoesPresentRuleCargoCountPerType> cargoCountPerType;

    /**
     * 总装备量.
     */
    @JsonProperty("count")
    private Integer count;

    /**
     * 如果货物位置表示，则为 {@code true}
     */
    @JsonProperty("satisfied")
    private Boolean satisfied;
}
