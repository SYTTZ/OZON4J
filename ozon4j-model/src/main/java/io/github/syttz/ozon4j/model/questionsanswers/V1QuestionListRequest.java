package io.github.syttz.ozon4j.model.questionsanswers;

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
public class V1QuestionListRequest {

    @JsonProperty("filter")
    private V1QuestionListRequestFilter filter;

    /**
     * 页面上最后值标识符. 完成第一个查询时,请将这个字段空置.
     */
    @JsonProperty("last_id")
    private String lastId;

    /**
     * 答案中的数值.
     *
     * 取值范围：最大值 100。
     */
    @JsonProperty("limit")
    private Long limit;

    @JsonProperty("sort_dir")
    private Questionv1GetQuestionListRequestSortDirEnum sortDir;
}
