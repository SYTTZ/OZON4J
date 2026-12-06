package io.github.syttz.ozon4j.model.betamethod;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 关于本地销售的信息.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Analyticsv1AnalyticsLocalSaleClustersItemsInfoResponseItemMetricsLocalData {

    /**
     * 地方销售指数是百分比.
     */
    @JsonProperty("index")
    private Double index;

    /**
     * 货物量,本地交付.
     */
    @JsonProperty("local_quantity")
    private Long localQuantity;

    /**
     * 商品的总数.
     */
    @JsonProperty("total_quantity")
    private Long totalQuantity;
}
