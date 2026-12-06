package io.github.syttz.ozon4j.model.premium;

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
public class V1AnalyticsProductQueriesResponse {

    @JsonProperty("analytics_period")
    private AnalyticsProductQueriesResponseAnalyticsPeriod analyticsPeriod;

    /**
     * 商品列表.
     */
    @JsonProperty("items")
    private List<V1AnalyticsProductQueriesResponseItem> items;

    /**
     * 页面数量.
     */
    @JsonProperty("page_count")
    private Long pageCount;

    /**
     * 总数是所有请求.
     */
    @JsonProperty("total")
    private Long total;
}
