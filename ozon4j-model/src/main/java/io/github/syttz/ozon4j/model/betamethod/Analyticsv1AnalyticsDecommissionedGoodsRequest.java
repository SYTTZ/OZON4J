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
public class Analyticsv1AnalyticsDecommissionedGoodsRequest {

    @JsonProperty("filter")
    private Analyticsv1AnalyticsDecommissionedGoodsRequestFilter filter;

    /**
     * 查询中返回的页面号码.
     */
    @JsonProperty("page")
    private Integer page;

    /**
     * 页面上的元素数量.
     *
     * 取值范围：最小值 1，最大值 99。
     */
    @JsonProperty("page_size")
    private Integer pageSize;

    @JsonProperty("sort_by")
    private Analyticsv1AnalyticsDecommissionedGoodsRequestSortByEnum sortBy;

    @JsonProperty("sort_dir")
    private Analyticsv1AnalyticsDecommissionedGoodsRequestSortDirEnum sortDir;
}
