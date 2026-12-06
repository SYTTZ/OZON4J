package io.github.syttz.ozon4j.model.pricingstrategy;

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
public class V1UpdateStatusStrategyRequest {

    /**
     * 战略状态: - {@code true} 启动, - {@code false} 关闭.
     */
    @JsonProperty("enabled")
    private Boolean enabled;

    /**
     * 战略标识符.
     */
    @JsonProperty("strategy_id")
    private String strategyId;
}
