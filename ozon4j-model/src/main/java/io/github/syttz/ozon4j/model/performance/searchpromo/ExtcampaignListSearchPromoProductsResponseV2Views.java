package io.github.syttz.ozon4j.model.performance.searchpromo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Информация о просмотрах.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExtcampaignListSearchPromoProductsResponseV2Views {

    /**
     * Количество просмотров товара за предыдущую неделю.
     */
    @JsonProperty("previousWeek")
    private Long previousWeek;

    /**
     * Количество просмотров товара за последние 7 дней.
     */
    @JsonProperty("thisWeek")
    private Long thisWeek;
}
