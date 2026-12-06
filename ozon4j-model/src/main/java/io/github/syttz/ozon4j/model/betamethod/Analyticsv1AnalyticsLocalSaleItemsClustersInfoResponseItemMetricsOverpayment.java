package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于物流过账的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponseItemMetricsOverpayment {

    /**
     * 区别在当地销售的价格.
     */
    @JsonProperty("delta")
    private Double delta;

    /**
     * 对于非本地销售的价格.
     */
    @JsonProperty("non_local_delivery")
    private Double nonLocalDelivery;

    /**
     * 总额的费用.
     */
    @JsonProperty("total")
    private Double total;
}
