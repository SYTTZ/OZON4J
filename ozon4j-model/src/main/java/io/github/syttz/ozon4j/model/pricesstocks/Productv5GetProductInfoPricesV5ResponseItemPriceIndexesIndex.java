package io.github.syttz.ozon4j.model.pricesstocks;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 价格是对方的价格.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Productv5GetProductInfoPricesV5ResponseItemPriceIndexesIndex {

    /**
     * 竞争对手的最低价格.
     */
    @JsonProperty("min_price")
    private Double minPrice;

    /**
     * 竞争对手的最低价格货币.
     */
    @JsonProperty("min_price_currency")
    private String minPriceCurrency;

    /**
     * 竞争对手的商品价格,以卖家的货币.
     */
    @JsonProperty("min_price_in_seller")
    private Double minPriceInSeller;

    /**
     * 卖家的货币.
     */
    @JsonProperty("min_price_in_seller_currency")
    private String minPriceInSellerCurrency;

    @JsonProperty("price_index_color")
    private Productv5ColorIndex priceIndexColor;

    /**
     * 价格指数的值.
     */
    @JsonProperty("price_index_value")
    private Double priceIndexValue;
}
