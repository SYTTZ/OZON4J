package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 其他平台的竞争对手的价格.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class PriceIndexesIndexDataExternal {

    /**
     * 其他平台的竞争对手的最低价格.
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
