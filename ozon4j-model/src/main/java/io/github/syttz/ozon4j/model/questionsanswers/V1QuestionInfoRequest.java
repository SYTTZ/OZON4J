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
public class V1QuestionInfoRequest {

    /**
     * 问题标识符.
     */
    @JsonProperty("question_id")
    private String questionId;
}
