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
public class Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponseItem {

    /**
     * 集群标识符.
     */
    @JsonProperty("cluster_to_id")
    private Long clusterToId;

    @JsonProperty("item")
    private Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponseItemItemInfo item;

    @JsonProperty("metrics")
    private Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponseItemMetrics metrics;
}
