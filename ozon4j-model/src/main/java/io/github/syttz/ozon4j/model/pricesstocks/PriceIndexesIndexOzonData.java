package io.github.syttz.ozon4j.model.pricesstocks;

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
public class PriceIndexesIndexOzonData {

    /**
     * 对于Ozon的竞争对手,商品的最低价格.
     */
    @JsonProperty("min_price")
    private Double minPrice;

    /**
     * 价格的货币.
     */
    @JsonProperty("min_price_currency")
    private String minPriceCurrency;

    /**
     * 价格最低价格是卖家货币的价格.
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
