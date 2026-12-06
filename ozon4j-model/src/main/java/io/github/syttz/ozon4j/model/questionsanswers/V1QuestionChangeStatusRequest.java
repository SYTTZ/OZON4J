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
public class V1QuestionChangeStatusRequest {

    /**
     * 问题标识符.
     */
    @JsonProperty("question_ids")
    private List<String> questionIds;

    /**
     * 问题状态: - {@code NEW} 新, - {@code VIEWED} 查看, - {@code PROCESSED} 处理.
     */
    @JsonProperty("status")
    private String status;
}
