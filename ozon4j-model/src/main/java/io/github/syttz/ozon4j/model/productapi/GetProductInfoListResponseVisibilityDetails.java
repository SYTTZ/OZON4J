package io.github.syttz.ozon4j.model.productapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品的可视性设置.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetProductInfoListResponseVisibilityDetails {

    /**
     * 如果定价是{@code true}.
     */
    @JsonProperty("has_price")
    private Boolean hasPrice;

    /**
     * 如果有剩余品,
     */
    @JsonProperty("has_stock")
    private Boolean hasStock;
}
