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
public class ExtcampaignPatchProductCampaignRequest {

    @JsonProperty("autopilot")
    private ExtcampaignPatchProductCampaignAutopilotProperties autopilot;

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
     * Ограничение общего бюджета рекламной кампании. Единица измерения — одна миллионная доля рубля, округляется до копеек. Например, значение {@code 1 000 000} в параметре равно 1 рублю.
     */
    @JsonProperty("budget")
    private Long budget;

    /**
     * Ограничение дневного бюджета рекламной кампании. Единица измерения — одна миллионная доля рубля, округляется до копеек. Например, значение {@code 1 000 000} в параметре равно 1 рублю.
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
}
