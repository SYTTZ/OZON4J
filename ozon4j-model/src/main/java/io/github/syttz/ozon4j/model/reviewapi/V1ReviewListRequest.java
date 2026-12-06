package io.github.syttz.ozon4j.model.reviewapi;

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
public class V1ReviewListRequest {

    /**
     * 页面上最后回复的标识符.
     */
    @JsonProperty("last_id")
    private String lastId;

    /**
     * 答案的回复数量:最少是20,最多是100.
     */
    @JsonProperty("limit")
    private Integer limit;

    /**
     * 排序方向: - 随着增长的{@code ASC},随着减少的{@code DESC}.
     */
    @JsonProperty("sort_dir")
    private String sortDir;

    /**
     * 评论状态: - {@code ALL} 所有, - {@code UNPROCESSED} 未经处理, - {@code PROCESSED} 未经处理.
     */
    @JsonProperty("status")
    private String status;
}
