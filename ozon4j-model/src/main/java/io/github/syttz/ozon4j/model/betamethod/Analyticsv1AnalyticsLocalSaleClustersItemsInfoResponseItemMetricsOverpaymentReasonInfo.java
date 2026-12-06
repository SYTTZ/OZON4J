package io.github.syttz.ozon4j.model.betamethod;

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
public class Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponseItemMetricsOverpaymentReasonInfo {

    /**
     * 现在我们要做什么?
     */
    @JsonProperty("amount")
    private Double amount;

    /**
     * 商品数量.
     */
    @JsonProperty("quantity")
    private Long quantity;

    @JsonProperty("reason")
    private Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponseItemMetricsOverpaymentReasonInfoOverpaymentReasonEnum reason;
}
