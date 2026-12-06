package io.github.syttz.ozon4j.model.promosbeta;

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
public class Actionsv1ActionsAutoAddProductsUpdateRequestToUpdate {

    /**
     * 如果传递不整数,价格会大大圆.
     */
    @JsonProperty("action_price")
    private Double actionPrice;

    /**
     * 价格的货币.
     */
    @JsonProperty("currency")
    private String currency;

    /**
     * 需要添加或更新的商品标识符.
     */
    @JsonProperty("product_id")
    private Long productId;

    /**
     * 股票中的商品数量.
     */
    @JsonProperty("quantity")
    private Long quantity;
}
