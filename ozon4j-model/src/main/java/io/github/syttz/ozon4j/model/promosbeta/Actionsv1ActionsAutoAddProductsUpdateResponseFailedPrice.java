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
public class Actionsv1ActionsAutoAddProductsUpdateResponseFailedPrice {

    /**
     * 产品标识符在Ozon系统中  {@code product_id}.
     */
    @JsonProperty("key")
    private Long key;

    /**
     * 问题价格值: - 如果商品价格超过{@code max_discount_price}  {@code max_discount_price}参数值; - 如果商品折扣超过95% 价格有95%折扣.
     */
    @JsonProperty("value")
    private Double value;
}
