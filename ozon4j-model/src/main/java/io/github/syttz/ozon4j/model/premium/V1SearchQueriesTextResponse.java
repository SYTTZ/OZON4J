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
public class V1SearchQueriesTextResponse {

    /**
     * 页面上搜索查询的数量.
     */
    @JsonProperty("offset")
    private Long offset;

    /**
     * 搜索信息.
     */
    @JsonProperty("search_queries")
    private List<V1SearchQueriesTextResponseSearchQuery> searchQueries;

    /**
     * 搜索的总数.
     */
    @JsonProperty("total")
    private Long total;
}
