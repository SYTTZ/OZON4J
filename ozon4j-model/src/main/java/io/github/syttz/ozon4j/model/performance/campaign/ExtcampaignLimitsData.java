package io.github.syttz.ozon4j.model.performance.campaign;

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
public class ExtcampaignLimitsData {

    /**
     * Минимальная ставка для категории второго уровня. Если категории нет в списке, применяется минимальная ставка для инструмента.
     */
    @JsonProperty("categories")
    private List<ExtcampaignCategoriesLimits> categories;

    /**
     * Максимальная ставка в рублях.
     */
    @JsonProperty("maxBid")
    private Double maxBid;

    /**
     * Минимальная ставка в рублях.
     */
    @JsonProperty("minBid")
    private Double minBid;

    /**
     * Тип инструмента
     */
    @JsonProperty("objectType")
    private ExtcampaignLimitsDataObjectType objectType;

    /**
     * Способ оплаты
     */
    @JsonProperty("paymentMethod")
    private ExtcampaignLimitsDataPaymentMethod paymentMethod;

    /**
     * Тип кампании
     */
    @JsonProperty("placement")
    private ExtcampaignLimitsDataPlacement placement;
}
