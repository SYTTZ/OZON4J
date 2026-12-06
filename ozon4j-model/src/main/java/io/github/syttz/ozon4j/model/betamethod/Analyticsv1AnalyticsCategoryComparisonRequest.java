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
public class Analyticsv1AnalyticsCategoryComparisonRequest {

    @JsonProperty("filter")
    private Analyticsv1AnalyticsCategoryComparisonRequestFilter filter;

    @JsonProperty("group")
    private Analyticsv1AnalyticsCategoryComparisonRequestGroupEnum group;

    /**
     * 答案中的数值.
     *
     * 取值范围：最大值 100。
     */
    @JsonProperty("limit")
    private Long limit;

    @JsonProperty("metric")
    private Analyticsv1AnalyticsCategoryComparisonRequestMetricEnum metric;

    /**
     * 如果答案中错过的元素数量,例如,如果 {@code offset = 10},答案将从第11个发现的元素开始.
     */
    @JsonProperty("offset")
    private Long offset;

    @JsonProperty("period")
    private Analyticsv1AnalyticsCategoryComparisonRequestPeriodEnum period;

    @JsonProperty("sort")
    private Analyticsv1AnalyticsCategoryComparisonRequestSortEnum sort;
}
