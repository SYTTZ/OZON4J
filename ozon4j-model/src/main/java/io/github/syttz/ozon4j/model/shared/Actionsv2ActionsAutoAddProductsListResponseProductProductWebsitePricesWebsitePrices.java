package io.github.syttz.ozon4j.model.shared;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 货物价格按运输方式.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Actionsv2ActionsAutoAddProductsListResponseProductProductWebsitePricesWebsitePrices {

    @JsonProperty("black_price")
    private io.github.syttz.ozon4j.model.promos.MoneyMoneyPrice blackPrice;

    @JsonProperty("green_price")
    private MoneyMoneyGreenprice greenPrice;
}
