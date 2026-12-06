package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 商品价格最高.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Analyticsv1AnalyticsLocalSaleTotalRequestOverpaymentItem {

    /**
     * 应对货物数量.
     */
    @JsonProperty("count")
    private Integer count;

    /**
     * 要获得最多过付的商品，请传 {@code true}
     */
    @JsonProperty("with_top_overpayment_items")
    private Boolean withTopOverpaymentItems;
}
