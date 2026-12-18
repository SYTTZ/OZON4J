package io.github.syttz.ozon4j.model.performance.ad;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Параметры для расчёта при обновлении кампании.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class CalculateDynamicBudgetRequestUpdateCampaignScenario {

    /**
     * Товары, которые добавили в кампанию.
     */
    @JsonProperty("addingSkus")
    private List<Long> addingSkus;

    @JsonProperty("autopilotStrategy")
    private CamptypeMaybeProductAutopilotStrategy autopilotStrategy;

    /**
     * Идентификатор кампании.
     */
    @JsonProperty("campaignId")
    private Long campaignId;
}
