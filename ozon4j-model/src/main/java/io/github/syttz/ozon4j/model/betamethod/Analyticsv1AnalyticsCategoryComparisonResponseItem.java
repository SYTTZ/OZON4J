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
public class Analyticsv1AnalyticsCategoryComparisonResponseItem {

    /**
     * 卖家,品牌或类目的标识符.
     */
    @JsonProperty("id")
    private String id;

    /**
     * 卖家,品牌或类目的名称.
     */
    @JsonProperty("label")
    private String label;

    /**
     * 排名最高.
     */
    @JsonProperty("max_rating")
    private Long maxRating;

    /**
     * 平均价格.
     */
    @JsonProperty("metric_aiv")
    private Double metricAiv;

    /**
     * 平均价格的动态.
     */
    @JsonProperty("metric_aiv_growth")
    private Double metricAivGrowth;

    /**
     * 品牌数量.
     */
    @JsonProperty("metric_brands")
    private Long metricBrands;

    /**
     * 赎回的部分.
     */
    @JsonProperty("metric_buyout")
    private Double metricBuyout;

    /**
     * 排名中的一部分.
     */
    @JsonProperty("metric_category_share")
    private Double metricCategoryShare;

    /**
     * 交货集群数量
     */
    @JsonProperty("metric_clusters")
    private Long metricClusters;

    /**
     * 订单的总量.
     */
    @JsonProperty("metric_gmv")
    private Double metricGmv;

    /**
     * 订单数量动态.
     */
    @JsonProperty("metric_gmv_growth")
    private Double metricGmvGrowth;

    /**
     * 订购的商品数量.
     */
    @JsonProperty("metric_items")
    private Long metricItems;

    /**
     * 销售者占比最高.
     */
    @JsonProperty("metric_leader_share")
    private Double metricLeaderShare;

    /**
     * 卖家数量.
     */
    @JsonProperty("metric_sellers")
    private Long metricSellers;

    /**
     * 卖家在评级中的位置.
     */
    @JsonProperty("rating")
    private Long rating;
}
