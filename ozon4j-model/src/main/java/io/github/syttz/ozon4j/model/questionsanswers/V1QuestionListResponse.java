package io.github.syttz.ozon4j.model.questionsanswers;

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
public class V1QuestionListResponse {

    /**
     * 问题.
     */
    @JsonProperty("questions")
    private List<V1QuestionListResponseQuestions> questions;

    /**
     * 页面上最后值的标识符. 为了获得下列值,请在下一个查询中输入{@code last_id}参数中的值.
     */
    @JsonProperty("last_id")
    private String lastId;

    /**
     * 如果不是所有的问题都回到了答案中，则为 {@code true}
     */
    @JsonProperty("has_next")
    private Boolean hasNext;
}
