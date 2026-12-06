package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品选.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Productv3GetProductListRequestFilter {

    /**
     * 选器是{@code offer_id}. 你可以输送一个值列表.
     */
    @JsonProperty("offer_id")
    private List<String> offerId;

    /**
     * 选器是{@code product_id}. 你可以输送一个值列表.
     */
    @JsonProperty("product_id")
    private List<Long> productId;

    /**
     * 选器是{@code sku}. 你可以输送一个值列表.
     */
    @JsonProperty("skus")
    private List<Long> skus;

    @JsonProperty("visibility")
    private Productv3GetProductListRequestFilterFilterVisibility visibility;
}
