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
public class Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequest {

    @JsonProperty("filter")
    private Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestFilter filter;

    /**
     * 应对货物数量.
     *
     * 取值范围：最小值 1，最大值 1000。
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * 如果答案中错过的元素数量,例如,如果 {@code offset = 10},答案将从第11个发现的元素开始.
     */
    @JsonProperty("offset")
    private Long offset;

    @JsonProperty("sort_by")
    private Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestSortByEnum sortBy;

    @JsonProperty("sort_dir")
    private Analyticsv1AnalyticsLocalSaleClustersItemsInfoRequestSortDirEnum sortDir;
}
