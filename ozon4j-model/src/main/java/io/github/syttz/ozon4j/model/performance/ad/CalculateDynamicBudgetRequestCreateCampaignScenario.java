package io.github.syttz.ozon4j.model.performance.ad;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Параметры для расчёта при создании кампании.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class CalculateDynamicBudgetRequestCreateCampaignScenario {

    @JsonProperty("autopilotStrategy")
    private CamptypeDBproductAutopilotStrategy autopilotStrategy;

    @JsonProperty("placement")
    private AdvcamptypePlacement placement;

    /**
     * Количество товаров.
     */
    @JsonProperty("skusCount")
    private Long skusCount;
}
