package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 价格与Ozon的竞争对手.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class PriceIndexesIndexDataOzon {

    /**
     * 对于Ozon的竞争对手,商品的最低价格.
     */
    @JsonProperty("minimal_price")
    private String minimalPrice;

    /**
     * 价格的货币.
     */
    @JsonProperty("minimal_price_currency")
    private String minimalPriceCurrency;

    /**
     * 价格指数的值.
     */
    @JsonProperty("price_index_value")
    private Double priceIndexValue;
}
