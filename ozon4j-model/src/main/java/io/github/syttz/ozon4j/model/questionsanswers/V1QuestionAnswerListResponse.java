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
public class V1QuestionAnswerListResponse {

    /**
     * 答案.
     */
    @JsonProperty("answers")
    private List<V1QuestionAnswerListResponseAnswers> answers;

    /**
     * 页面上最后值的标识符. 为了获得下列值,请在下一个查询中输入{@code last_id}参数中的值.
     */
    @JsonProperty("last_id")
    private String lastId;
}
