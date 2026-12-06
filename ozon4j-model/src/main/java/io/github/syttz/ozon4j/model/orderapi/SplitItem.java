package io.github.syttz.ozon4j.model.orderapi;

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
public class SplitItem {

    /**
     * 卖家系统中的商品标识符
     */
    @JsonProperty("offer_id")
    private String offerId;

    @JsonProperty("price")
    private OrderCreateRequestPrice price;

    /**
     * 商品的数量.
     */
    @JsonProperty("quantity")
    private Long quantity;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;
}
