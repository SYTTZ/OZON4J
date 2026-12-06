package io.github.syttz.ozon4j.model.reviewapi;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 以下字段组至少提供一组：`review_id`。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class V1CommentListRequest {

    @JsonProperty("filter")
    private Reviewv1CommentListRequestFilter filter;

    /**
     * 答案中的值限制. 最低20. 最高100.
     */
    @JsonProperty("limit")
    private Integer limit;

    /**
     * 答案中将被遗漏的元素数量.例如,如果是{@code offset = 10},答案将从找到的元素第11个开始.
     */
    @JsonProperty("offset")
    private Integer offset;

    /**
     * 报名证.
     */
    @JsonProperty("review_id")
    private String reviewId;

    @JsonProperty("sort_dir")
    private V1CommentSort sortDir;
}
