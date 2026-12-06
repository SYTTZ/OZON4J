package io.github.syttz.ozon4j.model.premium;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 您的商品价格.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Productv1ProductPricesDetailsResponsePricePriceIndexIndexDataSelf {

    @JsonProperty("min_price")
    private MoneyMoneySelf minPrice;

    /**
     * 价格指数.
     */
    @JsonProperty("price_index")
    private Double priceIndex;

    /**
     * 这里是你商品的链接.
     */
    @JsonProperty("url")
    private String url;
}
