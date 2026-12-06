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
public class Productv1ProductPricesDetailsResponsePriceWeightIndex {

    /**
     * 果的价格指数.
     */
    @JsonProperty("self_wb_index")
    private Double selfWbIndex;

    /**
     * 价格最低.
     */
    @JsonProperty("self_wb_min_competitor_price")
    private List<MoneyMoneyMoneyMoney2> selfWbMinCompetitorPrice;

    /**
     * 关于"野"的价格.
     */
    @JsonProperty("self_wb_url")
    private String selfWbUrl;

    /**
     * 商品价格对商品总指数的影响的系数.
     */
    @JsonProperty("weight_percent")
    private Double weightPercent;
}
