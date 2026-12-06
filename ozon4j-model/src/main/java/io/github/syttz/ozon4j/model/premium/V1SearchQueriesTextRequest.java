package io.github.syttz.ozon4j.model.premium;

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
public class V1SearchQueriesTextRequest {

    /**
     * 页面上的值数量.
     *
     * 取值范围：最大值 50。
     */
    @JsonProperty("limit")
    private Long limit;

    /**
     * 答案中被遗漏的元素数量.
     *
     * 取值范围：最大值 50。
     */
    @JsonProperty("offset")
    private Long offset;

    @JsonProperty("sort_by")
    private SearchQueriesTextRequestSortBy sortBy;

    @JsonProperty("sort_dir")
    private SearchQueriesTextRequestSortDir sortDir;

    /**
     * 通过文字搜索.
     */
    @JsonProperty("text")
    private String text;
}
