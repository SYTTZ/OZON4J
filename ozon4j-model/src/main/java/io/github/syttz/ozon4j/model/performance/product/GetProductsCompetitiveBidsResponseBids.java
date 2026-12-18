package io.github.syttz.ozon4j.model.performance.product;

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
public class GetProductsCompetitiveBidsResponseBids {

    /**
     * Ставка.
     */
    @JsonProperty("bid")
    private Long bid;

    /**
     * SKU товара.
     */
    @JsonProperty("sku")
    private String sku;
}
