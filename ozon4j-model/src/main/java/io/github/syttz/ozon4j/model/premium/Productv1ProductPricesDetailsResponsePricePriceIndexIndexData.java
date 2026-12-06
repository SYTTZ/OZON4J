package io.github.syttz.ozon4j.model.premium;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 价格是竞争对手的商品.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Productv1ProductPricesDetailsResponsePricePriceIndexIndexData {

    @JsonProperty("min_price")
    private MoneyMoneyMoneyMoney2 minPrice;

    /**
     * 价格指数.
     */
    @JsonProperty("price_index")
    private Double priceIndex;

    /**
     * 引用一个竞争对手的商品.
     */
    @JsonProperty("url")
    private String url;
}
