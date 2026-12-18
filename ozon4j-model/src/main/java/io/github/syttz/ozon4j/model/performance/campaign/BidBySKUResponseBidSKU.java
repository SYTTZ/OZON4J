package io.github.syttz.ozon4j.model.performance.campaign;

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
public class BidBySKUResponseBidSKU {

    /**
     * Размер ставки.
     */
    @JsonProperty("bid")
    private Double bid;

    /**
     * Идентификатор товара: Ozon ID или SKU.
     */
    @JsonProperty("sku")
    private Long sku;
}
