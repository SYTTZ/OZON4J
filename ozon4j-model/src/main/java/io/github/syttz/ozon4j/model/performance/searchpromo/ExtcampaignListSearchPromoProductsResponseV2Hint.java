package io.github.syttz.ozon4j.model.performance.searchpromo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Максимальная ставка.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ExtcampaignListSearchPromoProductsResponseV2Hint {

    /**
     * Идентификатор кампании.
     */
    @JsonProperty("campaignId")
    private Long campaignId;

    /**
     * Название организации.
     */
    @JsonProperty("organisationTitle")
    private String organisationTitle;
}
