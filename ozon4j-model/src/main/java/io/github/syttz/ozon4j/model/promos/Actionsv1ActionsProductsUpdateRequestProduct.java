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
public class Actionsv1ActionsProductsUpdateRequestProduct {

    @JsonProperty("action_price")
    private MoneyMoneyActionprice actionPrice;

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * 股票中的商品单位数量 促销码.  弹性增强和  最大增强的股票设置不要传输.
     */
    @JsonProperty("stock")
    private Long stock;
}
