package io.github.syttz.ozon4j.model.pricesstocks;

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
public class V4GetProductInfoStocksRequestFilter {

    /**
     * 选器是{@code offer_id},可以传输一个值列表.
     */
    @JsonProperty("offer_id")
    private List<String> offerId;

    /**
     * 选器是{@code product_id},可以传输一个值列表.
     */
    @JsonProperty("product_id")
    private List<Long> productId;

    @JsonProperty("visibility")
    private V4Visibility visibility;

    @JsonProperty("with_quant")
    private FilterWithQuant withQuant;
}
