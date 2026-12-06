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
public class Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponseItem {

    /**
     * 交货集团.
     */
    @JsonProperty("macrolocal_cluster_to_id")
    private Long macrolocalClusterToId;

    @JsonProperty("metrics")
    private Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponseItemMetrics metrics;

    /**
     * 在 Ozon  SKU 系统中的商品标识符.
     */
    @JsonProperty("sku")
    private Long sku;
}
