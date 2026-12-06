package io.github.syttz.ozon4j.model.premium;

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
public class V1ProductPricesDetailsResponsePrice {

    @JsonProperty("customer_price")
    private io.github.syttz.ozon4j.model.betamethod.MoneyMoneyCustomerPrice customerPrice;

    /**
     * 子公司的折扣率.
     *
     * 已废弃
     */
    @JsonProperty("discount_percent")
    private Double discountPercent;

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;

    @JsonProperty("price")
    private MoneyMoneyMoneyMoney price;

    /**
     * 商品价格指数.
     */
    @JsonProperty("price_indexes")
    private List<Productv1ProductPricesDetailsResponsePricePriceIndex> priceIndexes;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;

    /**
     * 如果是{@code weight_index = null},则无法获得指数.
     */
    @JsonProperty("weight_index")
    private List<Productv1ProductPricesDetailsResponsePriceWeightIndex> weightIndex;
}
