package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponse {

    /**
     * 商品列表.
     */
    @JsonProperty("items")
    private List<Analyticsv1AnalyticsLocalSaleItemsClustersInfoResponseItem> items;

    /**
     * 商品的总数.
     */
    @JsonProperty("total")
    private Long total;
}
