package io.github.syttz.ozon4j.model.promos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Actionsv2ActionsAutoAddProductsUpdateRequestProductToActivate {

    @JsonProperty("action_price")
    private MoneyMoneyAutoaddActionprice actionPrice;

    /**
     * 商品的标识符.
     */
    @JsonProperty("id")
    private Long id;

    /**
     * 股票的商品单位数量 促销代码.   弹性增强和  最大增强.
     */
    @JsonProperty("stock")
    private Long stock;
}
