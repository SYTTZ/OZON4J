package io.github.syttz.ozon4j.model.promos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品的价格限制.如果通过 [/v1/product/import/prices] (#operation/ProductAPI_ImportProductsPrices) 或 [/v1/actions/products/update] (#operation/ActionsProductsUpdate) 改变商品的价格限制,则商品卡的价值会更新. 如果您在"促销代码"股之外添加商品,我们将改变商品卡的限价,即使它之前已经确定. 如果价值小于"弹性增强"或"最大增强"股的限额,我们将商品添加到股中,如果我们将商品从股中删除超过".
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class MoneyMoneyActionprice {

    /**
     * 金额.
     */
    @JsonProperty("amount")
    private String amount;

    /**
     * 货币.
     */
    @JsonProperty("currency")
    private String currency;
}
