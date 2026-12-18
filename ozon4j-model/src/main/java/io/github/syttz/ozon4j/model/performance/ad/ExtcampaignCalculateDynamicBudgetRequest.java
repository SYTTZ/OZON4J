package io.github.syttz.ozon4j.model.performance.ad;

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
public class ExtcampaignCalculateDynamicBudgetRequest {

    @JsonProperty("createCampaign")
    private CalculateDynamicBudgetRequestCreateCampaignScenario createCampaign;

    @JsonProperty("updateCampaign")
    private CalculateDynamicBudgetRequestUpdateCampaignScenario updateCampaign;
}
