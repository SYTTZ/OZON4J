package io.github.syttz.ozon4j.model.promos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 网站上的商品价格.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Actionsv2ActionsAutoAddProductsListResponseProductProductWebsitePrices {

    @JsonProperty("price")
    private MoneyMoneyWebsitePrices price;

    /**
     * 货物价格按运输方式.
     */
    @JsonProperty("prices_by_schema")
    private Map<String, Object> pricesBySchema;
}
