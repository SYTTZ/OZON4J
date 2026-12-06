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
public class Actionsv2ActionsAutoAddProductsUpdateResponseFailedPrice {

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("key")
    private Long key;

    /**
     * 问题价格的价值: - 如果商品价格超过该股票,则该股票的汽车补充价格是最大的价格; - 如果商品价格的折扣超过95%则,则该价格有95%的折扣.
     */
    @JsonProperty("value")
    private Double value;
}
