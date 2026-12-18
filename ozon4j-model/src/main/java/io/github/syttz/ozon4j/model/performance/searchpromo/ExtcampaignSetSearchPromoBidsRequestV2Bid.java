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
public class ExtcampaignSetSearchPromoBidsRequestV2Bid {

    /**
     * Ставка за 1 заказ (CPO), единица измерения — процент от цены товара.
     */
    @JsonProperty("bid")
    private Double bid;

    /**
     * Идентификатор товара.
     */
    @JsonProperty("sku")
    private Long sku;
}
