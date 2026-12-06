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
public class Productv4Filter {

    /**
     * 选器是{@code offer_id},可以传输一个值列表.
     */
    @JsonProperty("offer_id")
    private List<String> offerId;

    /**
     * 选器是{@code product_id},可以传输到1000个值.
     */
    @JsonProperty("product_id")
    private List<Long> productId;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private List<Long> sku;

    @JsonProperty("visibility")
    private Productv2GetProductListRequestFilterFilterVisibility visibility;
}
