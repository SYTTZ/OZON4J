package io.github.syttz.ozon4j.model.performance.searchpromo;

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
public class ExtcampaignListSearchPromoProductsRequestV2 {

    /**
     * Номер страницы. Пагинация начинается с единицы.
     */
    @JsonProperty("page")
    private Long page;

    /**
     * Размер страницы.
     */
    @JsonProperty("pageSize")
    private Long pageSize;
}
