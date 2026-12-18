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
public class ExtcampaignCalculateDynamicBudgetResponse {

    /**
     * Бюджет рекламной кампании. Единица измерения — одна миллионная доля рубля, округляется до копеек. Например, значение {@code 1 000 000} в параметре равно 1 рублю.
     */
    @JsonProperty("campaignBudget")
    private Long campaignBudget;

    /**
     * Минимальный бюджет.
     */
    @JsonProperty("dynamicBudget")
    private Long dynamicBudget;

    @JsonProperty("dynamicBudgetType")
    private CamptypeDynamicBudgetType dynamicBudgetType;

    /**
     * Сумма в рублях, на которую увеличивается минимальный бюджет за каждый добавленный в кампанию товар.
     */
    @JsonProperty("skuPrice")
    private Long skuPrice;
}
