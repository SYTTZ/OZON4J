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
public class ExtcampaignCreateProductCampaignRequestV2CPC {

    /**
     * Название рекламной кампании.
     */
    @JsonProperty("title")
    private String title;

    /**
     * Дата начала рекламной кампании по московскому времени.
     */
    @JsonProperty("fromDate")
    private String fromDate;

    /**
     * Дата окончания рекламной кампании по московскому времени.
     */
    @JsonProperty("toDate")
    private String toDate;

    /**
     * Ограничение дневного бюджета рекламной кампании. Единица измерения — одна миллионная доля рубля, округляется до
     *
     * 已废弃
     */
    @JsonProperty("dailyBudget")
    private Long dailyBudget;

    /**
     * Ограничение недельного бюджета рекламной кампании. Единица измерения — одна миллионная доля рубля, округляется до
     */
    @JsonProperty("weeklyBudget")
    private Long weeklyBudget;

    @JsonProperty("placement")
    private CreateProductCampaignRequestV2ProductCampaignPlacementV2 placement;

    @JsonProperty("productAutopilotStrategy")
    private CamptypeProductAutopilotStrategyCPC productAutopilotStrategy;
}
