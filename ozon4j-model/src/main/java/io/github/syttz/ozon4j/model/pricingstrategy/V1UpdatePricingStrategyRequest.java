package io.github.syttz.ozon4j.model.pricingstrategy;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1UpdatePricingStrategyRequest {

    /**
     * 竞争对手的名单.
     */
    @JsonProperty("competitors")
    private List<V1Competitor> competitors;

    /**
     * 战略标识符.
     */
    @JsonProperty("strategy_id")
    private String strategyId;

    /**
     * 战略的名称.
     */
    @JsonProperty("strategy_name")
    private String strategyName;
}
