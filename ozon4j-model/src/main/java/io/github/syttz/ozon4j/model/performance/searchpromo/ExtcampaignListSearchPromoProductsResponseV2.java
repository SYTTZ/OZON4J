package io.github.syttz.ozon4j.model.performance.searchpromo;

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
public class ExtcampaignListSearchPromoProductsResponseV2 {

    /**
     * Список товаров.
     */
    @JsonProperty("products")
    private List<ExtcampaignListSearchPromoProductsResponseV2Product> products;

    /**
     * Количество товаров.
     */
    @JsonProperty("total")
    private Long total;
}
